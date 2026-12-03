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
public final class nf implements md, ll3, fxb, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public nf(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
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
    public final void n(pd pdVar, int i) {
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
                        TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(j));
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
                            pdVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = yg7.s1(i2).X1(Long.valueOf(xgc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        xgc.h(i2).u(true);
                        ds7.f(i2).k(47, new Object[0]);
                        ds7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2((byte) 0));
                        ds7.e().k(296, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            pdVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        ds7.f(i2).k(2, 16);
                        yg7.s1(i2).A(j2, obj5, null);
                        ds7.e().k(296, 3, Long.valueOf(j));
                    }
                    pdVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = yg7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new cx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                ds7.f(i2).k(303, new Object[0]);
                gw6.d0(i2).l2(gw6.f2 ? 1 : 0, j);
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
        dg2 dg2Var = (dg2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = dg2Var.b;
            if (drawable instanceof ml7) {
                ml7 ml7Var = (ml7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                ml7Var.u(i, wwb.f((Bitmap) pair.second));
                ml7Var.v(wwbVar.M);
            }
            wwbVar.invalidate();
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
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
        final long j = ((nj7) arrayList.get(0)).a;
        Activity parentActivity = rl3Var2.getParentActivity();
        final int i4 = this.b;
        final ou0 ou0Var = new ou0(q5cVar, rl3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        yg7 s1 = yg7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(j));
            str2 = lhc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                tu0.a(parentActivity, i4, j2, j, botVerifierSettings, ou0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                tu0.a(activity, i4, j2, j, botVerifierSettings, ou0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final ky0 i6 = np8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = wt2.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ol.M(28.0f);
        int M2 = ol.M(28.0f);
        int i7 = wtb.Ti;
        ShapeDrawable c0 = wtb.c0(M, M2, wtb.w0(null, i7, false));
        qub M3 = uub.M(i7);
        frameLayout.setBackground(c0);
        uub.j(frameLayout, c0, M3, null, null);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(28.0f));
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(user2);
        af0Var.g(user2, oc0Var);
        frameLayout.addView(af0Var, sye.e(28, 28, 51));
        af0 af0Var2 = new af0(activity);
        af0Var2.setEmojiColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        af0Var2.setAnimatedEmojiDrawable(dm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(af0Var2, sye.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        tra traVar = new tra(activity);
        uub.W(traVar, wtb.j5, null);
        traVar.setTextSize(13);
        traVar.setEllipsizeByGradient(true);
        traVar.l(str2, false);
        traVar.setWidthWrapContent(true);
        frameLayout.addView(traVar, sye.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, sye.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = wtb.G6;
        uub.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (lhc.v(user3)) {
            textView.setText(of6.M0(2131752901, null));
        } else if (user3 != null) {
            textView.setText(of6.M0(2131752894, null));
        } else if (ne2.V(chat2)) {
            textView.setText(of6.M0(2131752900, null));
        } else {
            textView.setText(of6.M0(2131752896, null));
        }
        textView.setTypeface(ol.o());
        m.addView(textView, sye.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        uub.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ds7.i(textView2);
        textView2.setText(sx3.m(ol.T2(of6.a0(null, null, 2131752895, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, sye.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = yg7.s1(i4).l4.P2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final hz7 hz7Var = new hz7(activity, null);
        hz7Var.setForceForceUseCenter(true);
        hz7Var.setText(of6.M0(2131752899, null));
        hz7Var.setLeftPadding(ol.M(2.0f));
        uub.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, null);
        uub.l(editTextBoldCursor, 36, wtb.mg, null);
        if (of6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new pu0(hz7Var, editTextBoldCursor, (byte) 0));
        hz7Var.e(editTextBoldCursor);
        hz7Var.addView(editTextBoldCursor, sye.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(hz7Var, sye.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new ni());
        editTextBoldCursor.addTextChangedListener(new su0(editTextBoldCursor, f, hz7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            hz7Var.setVisibility(8);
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
            textView3.setText(of6.M0(i3, null));
            textView3.setPadding(ol.M(14.0f), ol.M(7.0f), ol.M(14.0f), ol.M(27.0f));
            m.addView(textView3, sye.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), sye.c(12.0f, -1));
        }
        final a61 a61Var = new a61(null, activity, true);
        a61Var.i(textView.getText(), false, true);
        m.addView(a61Var, sye.o(-1, 48));
        i6.N = m;
        a61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                a61 a61Var2 = a61.this;
                if (a61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    hz7 hz7Var2 = hz7Var;
                    hz7Var2.a(1.0f);
                    ol.B3(-6.0f, hz7Var2, null);
                    return;
                }
                a61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = yg7.s1(i10).o1(j2);
                setcustomverification.peer = yg7.s1(i10).j1(j);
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
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new co0(a61Var2, i6, ou0Var, (byte) 6));
            }
        });
        i6.O0 = true;
        i6.P0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        iq6 iq6Var = (iq6) this.d;
        iq6Var.e1.set(((ic3) iq6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public nf(rl3 rl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = rl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public nf(iq6 iq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = iq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public nf(wwb wwbVar, long j, dg2 dg2Var, int i) {
        this.d = wwbVar;
        this.c = j;
        this.e = dg2Var;
        this.b = i;
    }

    public nf(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
