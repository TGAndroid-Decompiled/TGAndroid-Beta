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
public final class jj6 extends csa implements xq5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final t69 K;
    public final t69 L;
    public boolean M;
    public final yq5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final xk6 Q;
    public final sy7 a;
    public final sy7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final wb0 e;
    public final bc0 f;
    public final m81 h;
    public final ri1 n;
    public final si1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public jj6(xk6 xk6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = xk6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        yq5 yq5Var = new yq5(0, false, false);
        this.N = yq5Var;
        yq5Var.I = true;
        yq5Var.K = false;
        yq5Var.H = false;
        yq5Var.L = false;
        yq5Var.a = xk6Var;
        yq5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, vxe.r(78, 78, 1));
        bc0 bc0Var = new bc0((atb) null);
        this.f = bc0Var;
        wb0 wb0Var = new wb0((byte) 7, context, this);
        this.e = wb0Var;
        wb0Var.setRoundRadius(gl.M(64.0f));
        bc0Var.f(13);
        bc0Var.j(5L, null, null, null);
        wb0Var.setImageDrawable(bc0Var);
        frameLayout.addView(wb0Var, vxe.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        m81 m81Var = new m81(this, context, paint, (byte) 14);
        this.h = m81Var;
        frameLayout.addView(m81Var, vxe.c(-1.0f, -1));
        m81Var.setOnClickListener(new View.OnClickListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        ri1 ri1Var = jj6Var.n;
                        t69 t69Var = jj6Var.K;
                        yq5 yq5Var2 = jj6Var.N;
                        if (jj6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yq5Var2.n(z, new yh6(jj6Var, (byte) 1), new o1(jj6Var, (byte) 26), 0);
                        jj6Var.M = false;
                        ri1Var.setAnimation(t69Var);
                        t69Var.H(0);
                        t69Var.K(43);
                        ri1Var.d();
                        return;
                    default:
                        if (jj6Var.Q.W.getTag() == null) {
                            jj6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        t69 t69Var = new t69(2131623959, gl.M(70.0f), gl.M(70.0f), false, null);
        this.K = t69Var;
        this.L = new t69(2131623967, gl.M(70.0f), gl.M(70.0f), false, null);
        ri1 ri1Var = new ri1((byte) 4, context, this);
        this.n = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        ri1Var.setAnimation(t69Var);
        ri1Var.setEnabled(false);
        ri1Var.setClickable(false);
        frameLayout.addView(ri1Var, vxe.c(-1.0f, -1));
        ri1Var.addOnAttachStateChangeListener(new ij6(this));
        si1 si1Var = new si1(this, context, (byte) 2);
        this.r = si1Var;
        si1Var.setSize(gl.M(30.0f));
        si1Var.setProgressColor(-1);
        frameLayout.addView(si1Var, vxe.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(ue6.M0(2131746055, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, vxe.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(ue6.M0(2131746056, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, vxe.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, vxe.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        sy7 sy7Var = new sy7(context, null);
        this.a = sy7Var;
        sy7Var.setText(ue6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        sy7 sy7Var2 = jj6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        sy7Var2.b(f2, f2, true);
                        return;
                    default:
                        sy7 sy7Var3 = jj6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        sy7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        sy7Var.e(editTextBoldCursor);
        sy7Var.addView(editTextBoldCursor, vxe.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        jj6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        jj6Var.h(null);
                        return true;
                }
            }
        });
        sy7 sy7Var2 = new sy7(context, null);
        this.b = sy7Var2;
        sy7Var2.setText(ue6.M0(2131748778, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        sy7 sy7Var22 = jj6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        sy7Var22.b(f2, f2, true);
                        return;
                    default:
                        sy7 sy7Var3 = jj6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        sy7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        sy7Var2.e(editTextBoldCursor2);
        sy7Var2.addView(editTextBoldCursor2, vxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        jj6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        jj6Var.h(null);
                        return true;
                }
            }
        });
        boolean N1 = gl.N1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (N1) {
            LinearLayout linearLayout = new LinearLayout(xk6Var.getParentActivity());
            linearLayout.setOrientation(0);
            sy7Var.setText(ue6.M0(2131750645, null));
            sy7Var2.setText(ue6.M0(2131748777, null));
            linearLayout.addView(sy7Var, vxe.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(sy7Var2, vxe.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                gl.F3(editTextBoldCursor2);
            }
        } else {
            sy7Var.setText(ue6.M0(2131750646, null));
            sy7Var2.setText(ue6.M0(2131748778, null));
            frameLayout2.addView(sy7Var, vxe.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(sy7Var2, vxe.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(ue6.M0(2131752545, "CancelRegistration"));
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        textView3.setPadding(0, gl.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, vxe.t(-2, -2, (ue6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        ri1 ri1Var2 = jj6Var.n;
                        t69 t69Var2 = jj6Var.K;
                        yq5 yq5Var2 = jj6Var.N;
                        if (jj6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yq5Var2.n(z, new yh6(jj6Var, (byte) 1), new o1(jj6Var, (byte) 26), 0);
                        jj6Var.M = false;
                        ri1Var2.setAnimation(t69Var2);
                        t69Var2.H(0);
                        t69Var2.K(43);
                        ri1Var2.d();
                        return;
                    default:
                        if (jj6Var.Q.W.getTag() == null) {
                            jj6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, vxe.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new cl((byte) 0));
        if (gl.N1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(gl.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, vxe.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        is9.b(textView4);
        String M0 = ue6.M0(2131743840, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new m31(this, (byte) 8), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new uv5(this, photoSize2, photoSize, (byte) 24));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        xk6 xk6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
            String M0 = ue6.M0(2131742496, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(ue6.M0(2131744488, "Stop"), new dj6(this, (byte) 0));
            alertDialog$Builder.j(ue6.M0(2131751728, "Continue"), null);
            xk6Var.showDialog(hdVar);
            return false;
        }
        xk6Var.y1(true, true);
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
    public sh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return ue6.M0(2131742358, "YourName");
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
        xk6 xk6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = xk6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            xk6.E1(this.a, true);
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
        xk6Var.B1(0, true);
        i = ((e) xk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new hc((byte) 0), new ew4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(gl.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            gl.F3(editTextBoldCursor);
        }
        gl.e3(new yh6(this, (byte) 3), xk6.A0);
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
            zd4.g(e, true);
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
        xk6 xk6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = xk6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            xk6Var.s0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(gl.G).start();
    }

    public final void o(boolean z) {
        ri1 ri1Var = this.n;
        if (ri1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        si1 si1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            ri1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ri1Var, property, 1.0f), ObjectAnimator.ofFloat(si1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new fd5(this, (byte) 15));
            this.s.start();
            return;
        }
        ri1Var.setAlpha(1.0f);
        ri1Var.setVisibility(0);
        si1Var.setAlpha(0.0f);
        si1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        xk6 xk6Var = this.Q;
        if (xk6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
        String M0 = ue6.M0(2131743841, "TermsOfService");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(ue6.M0(2131754712, "Accept"), new dj6(this, (byte) 1));
            alertDialog$Builder.g(ue6.M0(2131751561, "Decline"), new dj6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(ue6.M0(2131747548, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xk6Var.s0.text);
        z77.b(spannableStringBuilder, xk6Var.s0.entities, false, false, false, false, 0);
        hdVar.U = spannableStringBuilder;
        xk6Var.showDialog(hdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = etb.G6;
        this.E.setTextColor(etb.w0(null, i, false));
        int i2 = etb.D6;
        this.w.setTextColor(etb.w0(null, i2, false));
        int w0 = etb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = etb.l6;
        editTextBoldCursor.setCursorColor(etb.w0(null, i3, false));
        int w02 = etb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(etb.w0(null, i3, false));
        this.x.setTextColor(etb.w0(null, etb.q6, false));
        int w03 = etb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(etb.w0(null, etb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
