package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class of implements nd, ml3, fxb, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public of(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    if (j > 0) {
                        TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = X1.first_name;
                        String str2 = X1.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            qdVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = ah7.s1(i2).X1(Long.valueOf(ygc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        ygc.h(i2).u(true);
                        es7.f(i2).k(47, new Object[0]);
                        es7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new og2((byte) 0));
                        es7.e().k(296, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            qdVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        es7.f(i2).k(2, 16);
                        ah7.s1(i2).A(j2, obj5, null);
                        es7.e().k(296, 3, Long.valueOf(j));
                    }
                    qdVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ah7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new dx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                es7.f(i2).k(303, new Object[0]);
                iw6.d0(i2).l2(iw6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        wwb wwbVar = (wwb) this.d;
        eg2 eg2Var = (eg2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = eg2Var.b;
            if (drawable instanceof nl7) {
                nl7 nl7Var = (nl7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                nl7Var.u(i, wwb.f((Bitmap) pair.second));
                nl7Var.v(wwbVar.M);
            }
            wwbVar.invalidate();
        }
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        sl3 sl3Var2 = (sl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((oj7) arrayList.get(0)).a;
        Activity parentActivity = sl3Var2.getParentActivity();
        final int i4 = this.b;
        final pu0 pu0Var = new pu0(r5cVar, sl3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        ah7 s1 = ah7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(j));
            str2 = mhc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                uu0.a(parentActivity, i4, j2, j, botVerifierSettings, pu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                uu0.a(activity, i4, j2, j, botVerifierSettings, pu0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final ly0 i6 = op8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = zt2.l(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        l.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(28.0f);
        int M2 = pl.M(28.0f);
        int i7 = wtb.Ti;
        ShapeDrawable c0 = wtb.c0(M, M2, wtb.w0(null, i7, false));
        qub M3 = uub.M(i7);
        frameLayout.setBackground(c0);
        uub.j(frameLayout, c0, M3, null, null);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.k(user2);
        bf0Var.g(user2, pc0Var);
        frameLayout.addView(bf0Var, sye.e(28, 28, 51));
        bf0 bf0Var2 = new bf0(activity);
        bf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        bf0Var2.setAnimatedEmojiDrawable(em.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(bf0Var2, sye.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        ura uraVar = new ura(activity);
        uub.W(uraVar, wtb.j5, null);
        uraVar.setTextSize(13);
        uraVar.setEllipsizeByGradient(true);
        uraVar.l(str2, false);
        uraVar.setWidthWrapContent(true);
        frameLayout.addView(uraVar, sye.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, sye.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = wtb.G6;
        uub.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (mhc.v(user3)) {
            textView.setText(qf6.M0(2131752901, null));
        } else if (user3 != null) {
            textView.setText(qf6.M0(2131752894, null));
        } else if (oe2.V(chat2)) {
            textView.setText(qf6.M0(2131752900, null));
        } else {
            textView.setText(qf6.M0(2131752896, null));
        }
        textView.setTypeface(pl.o());
        l.addView(textView, sye.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        uub.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        es7.i(textView2);
        textView2.setText(tx3.m(pl.U2(qf6.a0(null, null, 2131752895, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, sye.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ah7.s1(i4).n4.P2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final iz7 iz7Var = new iz7(activity, null);
        iz7Var.setForceForceUseCenter(true);
        iz7Var.setText(qf6.M0(2131752899, null));
        iz7Var.setLeftPadding(pl.M(2.0f));
        uub.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, null);
        uub.l(editTextBoldCursor, 36, wtb.mg, null);
        if (qf6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(iz7Var, editTextBoldCursor, (byte) 0));
        iz7Var.e(editTextBoldCursor);
        iz7Var.addView(editTextBoldCursor, sye.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(iz7Var, sye.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new oi());
        editTextBoldCursor.addTextChangedListener(new tu0(editTextBoldCursor, f, iz7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            iz7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            uub.X(textView3, wtb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752898;
            } else {
                i3 = 2131752897;
            }
            textView3.setText(qf6.M0(i3, null));
            textView3.setPadding(pl.M(14.0f), pl.M(7.0f), pl.M(14.0f), pl.M(27.0f));
            l.addView(textView3, sye.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), sye.c(12.0f, -1));
        }
        final b61 b61Var = new b61(null, activity, true);
        b61Var.i(textView.getText(), false, true);
        l.addView(b61Var, sye.o(-1, 48));
        i6.N = l;
        b61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                b61 b61Var2 = b61.this;
                if (b61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    iz7 iz7Var2 = iz7Var;
                    iz7Var2.a(1.0f);
                    pl.C3(-6.0f, iz7Var2, null);
                    return;
                }
                b61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = ah7.s1(i10).o1(j2);
                setcustomverification.peer = ah7.s1(i10).j1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        setcustomverification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    setcustomverification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new do0(b61Var2, i6, pu0Var, (byte) 6));
            }
        });
        i6.O0 = true;
        i6.P0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        kq6 kq6Var = (kq6) this.d;
        kq6Var.e1.set(((jc3) kq6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public of(sl3 sl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = sl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public of(kq6 kq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = kq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public of(wwb wwbVar, long j, eg2 eg2Var, int i) {
        this.d = wwbVar;
        this.c = j;
        this.e = eg2Var;
        this.b = i;
    }

    public of(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
