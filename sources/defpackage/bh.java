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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_bots_setCustomVerification;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bh implements we, yp3, tac, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public bh(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        jac jacVar = (jac) this.d;
        zi2 zi2Var = (zi2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = zi2Var.b;
            if (drawable instanceof pu7) {
                pu7 pu7Var = (pu7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                pu7Var.v(i, jac.f((Bitmap) pair.second));
                pu7Var.w(jacVar.P);
            }
            jacVar.invalidate();
        }
    }

    @Override
    public final void run() {
        wz6 wz6Var = (wz6) this.d;
        wz6Var.h1.set(((uf3) wz6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        eq3 eq3Var2 = (eq3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((ps7) arrayList.get(0)).a;
        Activity parentActivity = eq3Var2.getParentActivity();
        final int i4 = this.b;
        final lw0 lw0Var = new lw0(gjcVar, eq3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        cq7 w1 = cq7.w1(i4);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(j));
            str2 = lvc.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == botVerifierSettings.icon) {
                qw0.a(parentActivity, i4, j2, j, botVerifierSettings, lw0Var);
                return true;
            }
            activity = parentActivity;
            user = b2;
            chat = null;
            user2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            str2 = str;
            if (O0.bot_verification_icon == botVerifierSettings.icon) {
                qw0.a(activity, i4, j2, j, botVerifierSettings, lw0Var);
                return true;
            }
            i4 = i4;
            chat = O0;
            user = null;
            user2 = O0;
        }
        boolean z4 = z3;
        final h01 j3 = k09.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = pl4.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(28.0f);
        int M2 = cn.M(28.0f);
        int i6 = d7c.Li;
        ShapeDrawable a0 = d7c.a0(M, M2, d7c.v0(null, i6, false));
        b8c M3 = f8c.M(i6);
        frameLayout.setBackground(a0);
        f8c.j(frameLayout, a0, M3, null, null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.k(user2);
        yg0Var.g(user2, le0Var);
        frameLayout.addView(yg0Var, eff.e(28, 28, 51));
        yg0 yg0Var2 = new yg0(activity);
        yg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.t9, false), PorterDuff.Mode.SRC_IN));
        int i7 = 3;
        yg0Var2.setAnimatedEmojiDrawable(rn.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(yg0Var2, eff.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        f8c.W(q4bVar, d7c.d5, null);
        q4bVar.setTextSize(13);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.l(str2, false);
        q4bVar.setWidthWrapContent(true);
        frameLayout.addView(q4bVar, eff.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, eff.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i8 = d7c.A6;
        f8c.X(textView, i8, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (lvc.v(user3)) {
            textView.setText(uo6.M0(2131752871, null));
        } else if (user3 != null) {
            textView.setText(uo6.M0(2131752864, null));
        } else if (fh2.V(chat2)) {
            textView.setText(uo6.M0(2131752870, null));
        } else {
            textView.setText(uo6.M0(2131752866, null));
        }
        textView.setTypeface(cn.o());
        m.addView(textView, eff.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        f8c.X(textView2, i8, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        v28.i(textView2);
        textView2.setText(s24.m(cn.W2(uo6.a0(null, null, 2131752865, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, eff.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = cq7.w1(i4).r4.U2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final da8 da8Var = new da8(activity, null);
        da8Var.setForceForceUseCenter(true);
        da8Var.setText(uo6.M0(2131752869, null));
        da8Var.setLeftPadding(cn.M(2.0f));
        f8c.X(editTextBoldCursor, i8, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        f8c.C(editTextBoldCursor, d7c.fg, null);
        f8c.l(editTextBoldCursor, 36, d7c.gg, null);
        if (uo6.a0) {
            i7 = 5;
        }
        editTextBoldCursor.setGravity(i7);
        editTextBoldCursor.setOnFocusChangeListener(new mw0(da8Var, editTextBoldCursor, (byte) 0));
        da8Var.e(editTextBoldCursor);
        da8Var.addView(editTextBoldCursor, eff.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(da8Var, eff.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new bk());
        editTextBoldCursor.addTextChangedListener(new pw0(editTextBoldCursor, f, da8Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            da8Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            f8c.X(textView3, d7c.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752868;
            } else {
                i3 = 2131752867;
            }
            textView3.setText(uo6.M0(i3, null));
            textView3.setPadding(cn.M(14.0f), cn.M(7.0f), cn.M(14.0f), cn.M(27.0f));
            m.addView(textView3, eff.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), eff.c(12.0f, -1));
        }
        final d81 d81Var = new d81(null, activity, true);
        d81Var.i(textView.getText(), false, true);
        m.addView(d81Var, eff.o(-1, 48));
        j3.Q = m;
        d81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                d81 d81Var2 = d81.this;
                if (d81Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    da8 da8Var2 = da8Var;
                    da8Var2.a(1.0f);
                    cn.E3(-6.0f, da8Var2, null);
                    return;
                }
                d81Var2.setLoading(true);
                TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                tLMethod_bots_setCustomVerification.enabled = true;
                int i9 = i4;
                tLMethod_bots_setCustomVerification.bot = cq7.w1(i9).s1(j2);
                tLMethod_bots_setCustomVerification.peer = cq7.w1(i9).n1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tLMethod_bots_setCustomVerification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    tLMethod_bots_setCustomVerification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_bots_setCustomVerification, new dq0(d81Var2, j3, lw0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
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
                        TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = b2.first_name;
                        String str2 = b2.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            efVar.dismiss();
                            return;
                        }
                        TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                        tLMethod_account_updateProfile.first_name = obj3;
                        b2.first_name = obj3;
                        tLMethod_account_updateProfile.last_name = obj4;
                        b2.last_name = obj4;
                        TLRPC.User b22 = cq7.w1(i2).b2(Long.valueOf(yuc.h(i2).e()));
                        if (b22 != null) {
                            b22.first_name = tLMethod_account_updateProfile.first_name;
                            b22.last_name = tLMethod_account_updateProfile.last_name;
                        }
                        yuc.h(i2).u(true);
                        v28.f(i2).k(49, new Object[0]);
                        v28.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new jj2((byte) 0));
                        v28.e().k(302, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = O0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            efVar.dismiss();
                            return;
                        }
                        O0.title = obj5;
                        v28.f(i2).k(2, 16);
                        cq7.w1(i2).A(j2, obj5, null);
                        v28.e().k(302, 3, Long.valueOf(j));
                    }
                    efVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(i2).s1(j);
                tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new zy0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                v28.f(i2).k(309, new Object[0]);
                i57.e0(i2).m2(i57.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public bh(eq3 eq3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = eq3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public bh(wz6 wz6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = wz6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public bh(jac jacVar, long j, zi2 zi2Var, int i) {
        this.d = jacVar;
        this.c = j;
        this.e = zi2Var;
        this.b = i;
    }

    public bh(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
