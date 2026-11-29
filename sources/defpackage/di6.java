package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class di6 extends ypa implements tp5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final q49 K;
    public final q49 L;
    public boolean M;
    public final up5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final rj6 Q;
    public final qw7 a;
    public final qw7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final mc0 e;
    public final rc0 f;
    public final b91 h;
    public final dj1 n;
    public final ej1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public di6(rj6 rj6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = rj6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        up5 up5Var = new up5(0, false, false);
        this.N = up5Var;
        up5Var.I = true;
        up5Var.K = false;
        up5Var.H = false;
        up5Var.L = false;
        up5Var.a = rj6Var;
        up5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, dve.r(78, 78, 1));
        rc0 rc0Var = new rc0((wqb) null);
        this.f = rc0Var;
        mc0 mc0Var = new mc0((byte) 7, context, this);
        this.e = mc0Var;
        mc0Var.setRoundRadius(hm.L(64.0f));
        rc0Var.f(13);
        rc0Var.j(5L, null, null, null);
        mc0Var.setImageDrawable(rc0Var);
        frameLayout.addView(mc0Var, dve.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b91 b91Var = new b91(this, context, paint, (byte) 15);
        this.h = b91Var;
        frameLayout.addView(b91Var, dve.c(-1.0f, -1));
        b91Var.setOnClickListener(new View.OnClickListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        dj1 dj1Var = di6Var.n;
                        q49 q49Var = di6Var.K;
                        up5 up5Var2 = di6Var.N;
                        if (di6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        up5Var2.n(z, new rg6(di6Var, (byte) 1), new o1(di6Var, (byte) 25), 0);
                        di6Var.M = false;
                        dj1Var.setAnimation(q49Var);
                        q49Var.H(0);
                        q49Var.K(43);
                        dj1Var.d();
                        return;
                    default:
                        if (di6Var.Q.W.getTag() == null) {
                            di6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        q49 q49Var = new q49(2131623959, hm.L(70.0f), hm.L(70.0f), false, null);
        this.K = q49Var;
        this.L = new q49(2131623967, hm.L(70.0f), hm.L(70.0f), false, null);
        dj1 dj1Var = new dj1((byte) 4, context, this);
        this.n = dj1Var;
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        dj1Var.setAnimation(q49Var);
        dj1Var.setEnabled(false);
        dj1Var.setClickable(false);
        frameLayout.addView(dj1Var, dve.c(-1.0f, -1));
        dj1Var.addOnAttachStateChangeListener(new ci6(this));
        ej1 ej1Var = new ej1(this, context, (byte) 2);
        this.r = ej1Var;
        ej1Var.setSize(hm.L(30.0f));
        ej1Var.setProgressColor(-1);
        frameLayout.addView(ej1Var, dve.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(nd6.M0(2131746033, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(hm.o());
        textView.setLineSpacing(hm.L(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, dve.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(nd6.M0(2131746034, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView2, dve.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, dve.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        qw7 qw7Var = new qw7(context, null);
        this.a = qw7Var;
        qw7Var.setText(nd6.M0(2131750622, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        qw7 qw7Var2 = di6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        qw7Var2.b(f2, f2, true);
                        return;
                    default:
                        qw7 qw7Var3 = di6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        qw7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(editTextBoldCursor, dve.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        di6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        di6Var.h(null);
                        return true;
                }
            }
        });
        qw7 qw7Var2 = new qw7(context, null);
        this.b = qw7Var2;
        qw7Var2.setText(nd6.M0(2131748754, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hm.L(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        qw7 qw7Var22 = di6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        qw7Var22.b(f2, f2, true);
                        return;
                    default:
                        qw7 qw7Var3 = di6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        qw7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        qw7Var2.e(editTextBoldCursor2);
        qw7Var2.addView(editTextBoldCursor2, dve.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        di6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        di6Var.h(null);
                        return true;
                }
            }
        });
        boolean M1 = hm.M1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (M1) {
            LinearLayout linearLayout = new LinearLayout(rj6Var.getParentActivity());
            linearLayout.setOrientation(0);
            qw7Var.setText(nd6.M0(2131750621, null));
            qw7Var2.setText(nd6.M0(2131748753, null));
            linearLayout.addView(qw7Var, dve.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(qw7Var2, dve.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                hm.E3(editTextBoldCursor2);
            }
        } else {
            qw7Var.setText(nd6.M0(2131750622, null));
            qw7Var2.setText(nd6.M0(2131748754, null));
            frameLayout2.addView(qw7Var, dve.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(qw7Var2, dve.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(nd6.M0(2131752521, "CancelRegistration"));
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(hm.L(2.0f), 1.0f);
        textView3.setPadding(0, hm.L(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, dve.t(-2, -2, (nd6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final di6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                di6 di6Var = this.b;
                switch (b) {
                    case 0:
                        dj1 dj1Var2 = di6Var.n;
                        q49 q49Var2 = di6Var.K;
                        up5 up5Var2 = di6Var.N;
                        if (di6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        up5Var2.n(z, new rg6(di6Var, (byte) 1), new o1(di6Var, (byte) 25), 0);
                        di6Var.M = false;
                        dj1Var2.setAnimation(q49Var2);
                        q49Var2.H(0);
                        q49Var2.K(43);
                        dj1Var2.d();
                        return;
                    default:
                        if (di6Var.Q.W.getTag() == null) {
                            di6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, dve.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new dm((byte) 0));
        if (hm.M1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(hm.L(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, dve.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        gq9.c(textView4);
        String M0 = nd6.M0(2131743818, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new a41(this, (byte) 8), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new gu5(this, photoSize2, photoSize, (byte) 25));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        rj6 rj6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
            String M0 = nd6.M0(2131742547, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131754041, "AreYouSureRegistration");
            alertDialog$Builder.g(nd6.M0(2131744466, "Stop"), new xh6(this, (byte) 0));
            alertDialog$Builder.j(nd6.M0(2131751704, "Continue"), null);
            rj6Var.showDialog(ieVar);
            return false;
        }
        rj6Var.y1(true, true);
        this.J = false;
        this.I = null;
        return true;
    }

    @Override
    public final void d() {
        this.J = false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return nd6.M0(2131742409, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signUp tL_auth_signUp;
        int i;
        if (this.J) {
            return;
        }
        rj6 rj6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = rj6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            rj6.E1(this.a, true);
            return;
        }
        this.J = true;
        boolean z = this.H;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLRPC.TL_auth_firebasePnvSignUp tL_auth_firebasePnvSignUp = new TLRPC.TL_auth_firebasePnvSignUp();
            tL_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tL_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_firebasePnvSignUp;
        } else {
            TLRPC.TL_auth_signUp tL_auth_signUp2 = new TLRPC.TL_auth_signUp();
            tL_auth_signUp2.phone_code_hash = this.G;
            tL_auth_signUp2.phone_number = this.F;
            tL_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tL_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_signUp2;
        }
        rj6Var.B1(0, true);
        i = ((e) rj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new lc((byte) 0), new iv4(this, (byte) 15), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(hm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            hm.E3(editTextBoldCursor);
        }
        hm.d3(new rg6(this, (byte) 3), rj6.A0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.Q.s0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        String string2 = bundle.getString("registerview_first");
        if (string2 != null) {
            this.c.setText(string2);
        }
        String string3 = bundle.getString("registerview_last");
        if (string3 != null) {
            this.d.setText(string3);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        rj6 rj6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = rj6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            rj6Var.s0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.c.setText("");
        this.d.setText("");
        this.F = bundle.getString("phoneFormated");
        this.G = bundle.getString("phoneHash");
        this.H = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.I = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(hm.G).start();
    }

    public final void o(boolean z) {
        dj1 dj1Var = this.n;
        if (dj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        ej1 ej1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            dj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dj1Var, property, 1.0f), ObjectAnimator.ofFloat(ej1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new zb5(this, (byte) 15));
            this.s.start();
            return;
        }
        dj1Var.setAlpha(1.0f);
        dj1Var.setVisibility(0);
        ej1Var.setAlpha(0.0f);
        ej1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        rj6 rj6Var = this.Q;
        if (rj6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
        String M0 = nd6.M0(2131743819, "TermsOfService");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        if (z) {
            alertDialog$Builder.j(nd6.M0(2131754712, "Accept"), new xh6(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131751537, "Decline"), new xh6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(nd6.M0(2131747526, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rj6Var.s0.text);
        s67.b(spannableStringBuilder, rj6Var.s0.entities, false, false, false, false, 0);
        ieVar.U = spannableStringBuilder;
        rj6Var.showDialog(ieVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = brb.G6;
        this.E.setTextColor(brb.w0(null, i, false));
        int i2 = brb.D6;
        this.w.setTextColor(brb.w0(null, i2, false));
        int w0 = brb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = brb.l6;
        editTextBoldCursor.setCursorColor(brb.w0(null, i3, false));
        int w02 = brb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(brb.w0(null, i3, false));
        this.x.setTextColor(brb.w0(null, brb.q6, false));
        int w03 = brb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(brb.w0(null, brb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void H(float f) {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
