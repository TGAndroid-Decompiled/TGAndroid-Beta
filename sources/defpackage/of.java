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
public final class of implements nd, ll3, wyb, ResultCallback {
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
                        TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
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
                        TLRPC.User X12 = kh7.s1(i2).X1(Long.valueOf(nic.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        nic.h(i2).u(true);
                        rt7.f(i2).k(49, new Object[0]);
                        rt7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2((byte) 0));
                        rt7.e().k(298, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            qdVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        rt7.f(i2).k(2, 16);
                        kh7.s1(i2).A(j2, obj5, null);
                        rt7.e().k(298, 3, Long.valueOf(j));
                    }
                    qdVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = kh7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new dx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                rt7.f(i2).k(305, new Object[0]);
                sw6.d0(i2).l2(sw6.f2 ? 1 : 0, j);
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
        nyb nybVar = (nyb) this.d;
        dg2 dg2Var = (dg2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = dg2Var.b;
            if (drawable instanceof yl7) {
                yl7 yl7Var = (yl7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                yl7Var.u(i, nyb.f((Bitmap) pair.second));
                yl7Var.v(nybVar.M);
            }
            nybVar.invalidate();
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        rl3 rl3Var2 = (rl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((zj7) arrayList.get(0)).a;
        Activity parentActivity = rl3Var2.getParentActivity();
        final int i4 = this.b;
        final pu0 pu0Var = new pu0(f7cVar, rl3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        kh7 s1 = kh7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(j));
            str2 = bjc.l(X1);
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
            TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(-j));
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
        final ly0 i6 = xq8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = tg4.l(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        l.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(28.0f);
        int M2 = pl.M(28.0f);
        int i7 = lvb.Ti;
        ShapeDrawable c0 = lvb.c0(M, M2, lvb.w0(null, i7, false));
        fwb M3 = jwb.M(i7);
        frameLayout.setBackground(c0);
        jwb.j(frameLayout, c0, M3, null, null);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(user2);
        bf0Var.g(user2, pc0Var);
        frameLayout.addView(bf0Var, j0f.e(28, 28, 51));
        bf0 bf0Var2 = new bf0(activity);
        bf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        bf0Var2.setAnimatedEmojiDrawable(em.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(bf0Var2, j0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        gta gtaVar = new gta(activity);
        jwb.W(gtaVar, lvb.j5, null);
        gtaVar.setTextSize(13);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.l(str2, false);
        gtaVar.setWidthWrapContent(true);
        frameLayout.addView(gtaVar, j0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, j0f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = lvb.G6;
        jwb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (bjc.v(user3)) {
            textView.setText(ag6.M0(2131752901, null));
        } else if (user3 != null) {
            textView.setText(ag6.M0(2131752894, null));
        } else if (ne2.V(chat2)) {
            textView.setText(ag6.M0(2131752900, null));
        } else {
            textView.setText(ag6.M0(2131752896, null));
        }
        textView.setTypeface(pl.o());
        l.addView(textView, j0f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        jwb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        rt7.i(textView2);
        textView2.setText(ux3.m(pl.U2(ag6.a0(null, null, 2131752895, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, j0f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = kh7.s1(i4).n4.Q2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final q08 q08Var = new q08(activity, null);
        q08Var.setForceForceUseCenter(true);
        q08Var.setText(ag6.M0(2131752899, null));
        q08Var.setLeftPadding(pl.M(2.0f));
        jwb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        jwb.C(editTextBoldCursor, lvb.lg, null);
        jwb.l(editTextBoldCursor, 36, lvb.mg, null);
        if (ag6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(q08Var, editTextBoldCursor, (byte) 0));
        q08Var.e(editTextBoldCursor);
        q08Var.addView(editTextBoldCursor, j0f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(q08Var, j0f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new oi());
        editTextBoldCursor.addTextChangedListener(new tu0(editTextBoldCursor, f, q08Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            q08Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            jwb.X(textView3, lvb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752898;
            } else {
                i3 = 2131752897;
            }
            textView3.setText(ag6.M0(i3, null));
            textView3.setPadding(pl.M(14.0f), pl.M(7.0f), pl.M(14.0f), pl.M(27.0f));
            l.addView(textView3, j0f.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), j0f.c(12.0f, -1));
        }
        final b61 b61Var = new b61(null, activity, true);
        b61Var.i(textView.getText(), false, true);
        l.addView(b61Var, j0f.o(-1, 48));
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
                    q08 q08Var2 = q08Var;
                    q08Var2.a(1.0f);
                    pl.C3(-6.0f, q08Var2, null);
                    return;
                }
                b61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = kh7.s1(i10).o1(j2);
                setcustomverification.peer = kh7.s1(i10).j1(j);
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
        vq6 vq6Var = (vq6) this.d;
        vq6Var.e1.set(((ic3) vq6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public of(rl3 rl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = rl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public of(vq6 vq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = vq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public of(nyb nybVar, long j, dg2 dg2Var, int i) {
        this.d = nybVar;
        this.c = j;
        this.e = dg2Var;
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
