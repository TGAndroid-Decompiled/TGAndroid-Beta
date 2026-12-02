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
public final class ek6 extends vsa implements sr5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final l79 K;
    public final l79 L;
    public boolean M;
    public final tr5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final sl6 Q;
    public final iz7 a;
    public final iz7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final jc0 e;
    public final oc0 f;
    public final y81 h;
    public final ej1 n;
    public final fj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public ek6(sl6 sl6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = sl6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        tr5 tr5Var = new tr5(0, false, false);
        this.N = tr5Var;
        tr5Var.I = true;
        tr5Var.K = false;
        tr5Var.H = false;
        tr5Var.L = false;
        tr5Var.a = sl6Var;
        tr5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, tye.r(78, 78, 1));
        oc0 oc0Var = new oc0((stb) null);
        this.f = oc0Var;
        jc0 jc0Var = new jc0((byte) 7, context, this);
        this.e = jc0Var;
        jc0Var.setRoundRadius(ol.M(64.0f));
        oc0Var.f(13);
        oc0Var.j(5L, null, null, null);
        jc0Var.setImageDrawable(oc0Var);
        frameLayout.addView(jc0Var, tye.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        y81 y81Var = new y81(this, context, paint, (byte) 14);
        this.h = y81Var;
        frameLayout.addView(y81Var, tye.c(-1.0f, -1));
        y81Var.setOnClickListener(new View.OnClickListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        ej1 ej1Var = ek6Var.n;
                        l79 l79Var = ek6Var.K;
                        tr5 tr5Var2 = ek6Var.N;
                        if (ek6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tr5Var2.n(z, new ti6(ek6Var, (byte) 1), new o1(ek6Var, (byte) 26), 0);
                        ek6Var.M = false;
                        ej1Var.setAnimation(l79Var);
                        l79Var.H(0);
                        l79Var.K(43);
                        ej1Var.d();
                        return;
                    default:
                        if (ek6Var.Q.W.getTag() == null) {
                            ek6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        l79 l79Var = new l79(2131623959, ol.M(70.0f), ol.M(70.0f), false, null);
        this.K = l79Var;
        this.L = new l79(2131623967, ol.M(70.0f), ol.M(70.0f), false, null);
        ej1 ej1Var = new ej1((byte) 4, context, this);
        this.n = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        ej1Var.setAnimation(l79Var);
        ej1Var.setEnabled(false);
        ej1Var.setClickable(false);
        frameLayout.addView(ej1Var, tye.c(-1.0f, -1));
        ej1Var.addOnAttachStateChangeListener(new dk6(this));
        fj1 fj1Var = new fj1(this, context, (byte) 2);
        this.r = fj1Var;
        fj1Var.setSize(ol.M(30.0f));
        fj1Var.setProgressColor(-1);
        frameLayout.addView(fj1Var, tye.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(pf6.M0(2131746052, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ol.o());
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, tye.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(pf6.M0(2131746053, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, tye.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, tye.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        iz7 iz7Var = new iz7(context, null);
        this.a = iz7Var;
        iz7Var.setText(pf6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        iz7 iz7Var2 = ek6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var2.b(f2, f2, true);
                        return;
                    default:
                        iz7 iz7Var3 = ek6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        iz7Var.e(editTextBoldCursor);
        iz7Var.addView(editTextBoldCursor, tye.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ek6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        ek6Var.h(null);
                        return true;
                }
            }
        });
        iz7 iz7Var2 = new iz7(context, null);
        this.b = iz7Var2;
        iz7Var2.setText(pf6.M0(2131748775, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ol.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        iz7 iz7Var22 = ek6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var22.b(f2, f2, true);
                        return;
                    default:
                        iz7 iz7Var3 = ek6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        iz7Var2.e(editTextBoldCursor2);
        iz7Var2.addView(editTextBoldCursor2, tye.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ek6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        ek6Var.h(null);
                        return true;
                }
            }
        });
        boolean N1 = ol.N1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (N1) {
            LinearLayout linearLayout = new LinearLayout(sl6Var.getParentActivity());
            linearLayout.setOrientation(0);
            iz7Var.setText(pf6.M0(2131750645, null));
            iz7Var2.setText(pf6.M0(2131748774, null));
            linearLayout.addView(iz7Var, tye.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(iz7Var2, tye.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                ol.F3(editTextBoldCursor2);
            }
        } else {
            iz7Var.setText(pf6.M0(2131750646, null));
            iz7Var2.setText(pf6.M0(2131748775, null));
            frameLayout2.addView(iz7Var, tye.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(iz7Var2, tye.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(pf6.M0(2131752545, "CancelRegistration"));
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        textView3.setPadding(0, ol.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, tye.t(-2, -2, (pf6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ek6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                ek6 ek6Var = this.b;
                switch (b) {
                    case 0:
                        ej1 ej1Var2 = ek6Var.n;
                        l79 l79Var2 = ek6Var.K;
                        tr5 tr5Var2 = ek6Var.N;
                        if (ek6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tr5Var2.n(z, new ti6(ek6Var, (byte) 1), new o1(ek6Var, (byte) 26), 0);
                        ek6Var.M = false;
                        ej1Var2.setAnimation(l79Var2);
                        l79Var2.H(0);
                        l79Var2.K(43);
                        ej1Var2.d();
                        return;
                    default:
                        if (ek6Var.Q.W.getTag() == null) {
                            ek6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, tye.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new kl((byte) 0));
        if (ol.N1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(ol.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, tye.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        ys9.b(textView4);
        String M0 = pf6.M0(2131743836, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new y31(this, (byte) 8), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new pw5(this, photoSize2, photoSize, (byte) 24));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        sl6 sl6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
            String M0 = pf6.M0(2131742492, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(pf6.M0(2131744484, "Stop"), new yj6(this, (byte) 0));
            alertDialog$Builder.j(pf6.M0(2131751728, "Continue"), null);
            sl6Var.showDialog(pdVar);
            return false;
        }
        sl6Var.y1(true, true);
        this.J = false;
        this.I = null;
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e() {
        this.J = false;
    }

    @Override
    public ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return pf6.M0(2131742354, "YourName");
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
        sl6 sl6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = sl6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            sl6.E1(this.a, true);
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
        sl6Var.B1(0, true);
        i = ((e) sl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new pc((byte) 0), new zw4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(ol.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            ol.F3(editTextBoldCursor);
        }
        ol.e3(new ti6(this, (byte) 3), sl6.A0);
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
            ve4.g(e, true);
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
        sl6 sl6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = sl6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            sl6Var.s0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(ol.G).start();
    }

    public final void o(boolean z) {
        ej1 ej1Var = this.n;
        if (ej1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        fj1 fj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            ej1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ej1Var, property, 1.0f), ObjectAnimator.ofFloat(fj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new ae5(this, (byte) 15));
            this.s.start();
            return;
        }
        ej1Var.setAlpha(1.0f);
        ej1Var.setVisibility(0);
        fj1Var.setAlpha(0.0f);
        fj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        sl6 sl6Var = this.Q;
        if (sl6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
        String M0 = pf6.M0(2131743837, "TermsOfService");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(pf6.M0(2131754712, "Accept"), new yj6(this, (byte) 1));
            alertDialog$Builder.g(pf6.M0(2131751561, "Decline"), new yj6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(pf6.M0(2131747545, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sl6Var.s0.text);
        t87.b(spannableStringBuilder, sl6Var.s0.entities, false, false, false, false, 0);
        pdVar.U = spannableStringBuilder;
        sl6Var.showDialog(pdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = xtb.G6;
        this.E.setTextColor(xtb.w0(null, i, false));
        int i2 = xtb.D6;
        this.w.setTextColor(xtb.w0(null, i2, false));
        int w0 = xtb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = xtb.l6;
        editTextBoldCursor.setCursorColor(xtb.w0(null, i3, false));
        int w02 = xtb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(xtb.w0(null, i3, false));
        this.x.setTextColor(xtb.w0(null, xtb.q6, false));
        int w03 = xtb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(xtb.w0(null, xtb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
