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
public final class ef implements ed, xj3, ztb, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ef(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        ptb ptbVar = (ptb) this.d;
        we2 we2Var = (we2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = we2Var.b;
            if (drawable instanceof pi7) {
                pi7 pi7Var = (pi7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                pi7Var.r(i, ptb.f((Bitmap) pair.second));
                pi7Var.s(ptbVar.M);
            }
            ptbVar.invalidate();
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        dk3 dk3Var2 = (dk3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((qg7) arrayList.get(0)).a;
        Activity parentActivity = dk3Var2.getParentActivity();
        final int i4 = this.b;
        final qt0 qt0Var = new qt0(k2cVar, dk3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        ce7 s1 = ce7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(j));
            str2 = cec.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                vt0.a(parentActivity, i4, j2, j, botVerifierSettings, qt0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                vt0.a(activity, i4, j2, j, botVerifierSettings, qt0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final nx0 i6 = km8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = ks2.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(28.0f);
        int M2 = gl.M(28.0f);
        int i7 = pqb.Ti;
        ShapeDrawable c0 = pqb.c0(M, M2, pqb.w0(null, i7, false));
        jrb M3 = nrb.M(i7);
        frameLayout.setBackground(c0);
        nrb.j(frameLayout, c0, M3, null, null);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(28.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(user2);
        de0Var.g(user2, rb0Var);
        frameLayout.addView(de0Var, que.e(28, 28, 51));
        de0 de0Var2 = new de0(activity);
        de0Var2.setEmojiColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        de0Var2.setAnimatedEmojiDrawable(vl.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(de0Var2, que.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        nrb.W(qoaVar, pqb.j5, null);
        qoaVar.setTextSize(13);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.l(str2, false);
        qoaVar.setWidthWrapContent(true);
        frameLayout.addView(qoaVar, que.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, que.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = pqb.G6;
        nrb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (cec.v(user3)) {
            textView.setText(sc6.M0(2131752901, null));
        } else if (user3 != null) {
            textView.setText(sc6.M0(2131752894, null));
        } else if (fd2.V(chat2)) {
            textView.setText(sc6.M0(2131752900, null));
        } else {
            textView.setText(sc6.M0(2131752896, null));
        }
        textView.setTypeface(gl.o());
        m.addView(textView, que.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        nrb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ep7.i(textView2);
        textView2.setText(yv3.m(gl.T2(sc6.a0(null, null, 2131752895, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, que.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ce7.s1(i4).l4.N2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final hw7 hw7Var = new hw7(activity, null);
        hw7Var.setForceForceUseCenter(true);
        hw7Var.setText(sc6.M0(2131752899, null));
        hw7Var.setLeftPadding(gl.M(2.0f));
        nrb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        nrb.C(editTextBoldCursor, pqb.lg, null);
        nrb.l(editTextBoldCursor, 36, pqb.mg, null);
        if (sc6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(hw7Var, editTextBoldCursor, (byte) 0));
        hw7Var.e(editTextBoldCursor);
        hw7Var.addView(editTextBoldCursor, que.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(hw7Var, que.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new fi());
        editTextBoldCursor.addTextChangedListener(new ut0(editTextBoldCursor, f, hw7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            hw7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            nrb.X(textView3, pqb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752898;
            } else {
                i3 = 2131752897;
            }
            textView3.setText(sc6.M0(i3, null));
            textView3.setPadding(gl.M(14.0f), gl.M(7.0f), gl.M(14.0f), gl.M(27.0f));
            m.addView(textView3, que.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), que.c(12.0f, -1));
        }
        final d51 d51Var = new d51(null, activity, true);
        d51Var.i(textView.getText(), false, true);
        m.addView(d51Var, que.o(-1, 48));
        i6.O = m;
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                d51 d51Var2 = d51.this;
                if (d51Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    hw7 hw7Var2 = hw7Var;
                    hw7Var2.a(1.0f);
                    gl.B3(-6.0f, hw7Var2, null);
                    return;
                }
                d51Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = ce7.s1(i10).o1(j2);
                setcustomverification.peer = ce7.s1(i10).j1(j);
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
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new fn0(d51Var2, i6, qt0Var, (byte) 6));
            }
        });
        i6.Q0 = true;
        i6.R0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        pn6 pn6Var = (pn6) this.d;
        pn6Var.e1.set(((sa3) pn6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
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
                            hdVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = ce7.s1(i2).X1(Long.valueOf(pdc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        pdc.h(i2).u(true);
                        ep7.f(i2).k(47, new Object[0]);
                        ep7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new gf2((byte) 0));
                        ep7.e().k(296, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            hdVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        ep7.f(i2).k(2, 16);
                        ce7.s1(i2).A(j2, obj5, null);
                        ep7.e().k(296, 3, Long.valueOf(j));
                    }
                    hdVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ce7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new fw0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                ep7.f(i2).k(303, new Object[0]);
                ot6.d0(i2).l2(ot6.f2 ? 1 : 0, j);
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

    public ef(dk3 dk3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = dk3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public ef(pn6 pn6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = pn6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public ef(ptb ptbVar, long j, we2 we2Var, int i) {
        this.d = ptbVar;
        this.c = j;
        this.e = we2Var;
        this.b = i;
    }

    public ef(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
