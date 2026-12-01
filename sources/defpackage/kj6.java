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
public final class kj6 extends bsa implements yq5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final r69 K;
    public final r69 L;
    public boolean M;
    public final zq5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final yk6 Q;
    public final ry7 a;
    public final ry7 b;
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

    public kj6(yk6 yk6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = yk6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        zq5 zq5Var = new zq5(0, false, false);
        this.N = zq5Var;
        zq5Var.I = true;
        zq5Var.K = false;
        zq5Var.H = false;
        zq5Var.L = false;
        zq5Var.a = yk6Var;
        zq5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, uxe.r(78, 78, 1));
        bc0 bc0Var = new bc0((ysb) null);
        this.f = bc0Var;
        wb0 wb0Var = new wb0((byte) 7, context, this);
        this.e = wb0Var;
        wb0Var.setRoundRadius(gl.M(64.0f));
        bc0Var.f(13);
        bc0Var.j(5L, null, null, null);
        wb0Var.setImageDrawable(bc0Var);
        frameLayout.addView(wb0Var, uxe.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        m81 m81Var = new m81(this, context, paint, (byte) 14);
        this.h = m81Var;
        frameLayout.addView(m81Var, uxe.c(-1.0f, -1));
        m81Var.setOnClickListener(new View.OnClickListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        ri1 ri1Var = kj6Var.n;
                        r69 r69Var = kj6Var.K;
                        zq5 zq5Var2 = kj6Var.N;
                        if (kj6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zq5Var2.n(z, new zh6(kj6Var, (byte) 1), new o1(kj6Var, (byte) 26), 0);
                        kj6Var.M = false;
                        ri1Var.setAnimation(r69Var);
                        r69Var.H(0);
                        r69Var.K(43);
                        ri1Var.d();
                        return;
                    default:
                        if (kj6Var.Q.W.getTag() == null) {
                            kj6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        r69 r69Var = new r69(2131623959, gl.M(70.0f), gl.M(70.0f), false, null);
        this.K = r69Var;
        this.L = new r69(2131623967, gl.M(70.0f), gl.M(70.0f), false, null);
        ri1 ri1Var = new ri1((byte) 4, context, this);
        this.n = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        ri1Var.setAnimation(r69Var);
        ri1Var.setEnabled(false);
        ri1Var.setClickable(false);
        frameLayout.addView(ri1Var, uxe.c(-1.0f, -1));
        ri1Var.addOnAttachStateChangeListener(new jj6(this));
        si1 si1Var = new si1(this, context, (byte) 2);
        this.r = si1Var;
        si1Var.setSize(gl.M(30.0f));
        si1Var.setProgressColor(-1);
        frameLayout.addView(si1Var, uxe.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(ve6.M0(2131746057, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, uxe.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(ve6.M0(2131746058, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, uxe.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, uxe.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        ry7 ry7Var = new ry7(context, null);
        this.a = ry7Var;
        ry7Var.setText(ve6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        ry7 ry7Var2 = kj6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ry7Var2.b(f2, f2, true);
                        return;
                    default:
                        ry7 ry7Var3 = kj6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ry7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        ry7Var.e(editTextBoldCursor);
        ry7Var.addView(editTextBoldCursor, uxe.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        kj6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        kj6Var.h(null);
                        return true;
                }
            }
        });
        ry7 ry7Var2 = new ry7(context, null);
        this.b = ry7Var2;
        ry7Var2.setText(ve6.M0(2131748778, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        ry7 ry7Var22 = kj6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ry7Var22.b(f2, f2, true);
                        return;
                    default:
                        ry7 ry7Var3 = kj6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ry7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        ry7Var2.e(editTextBoldCursor2);
        ry7Var2.addView(editTextBoldCursor2, uxe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        kj6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        kj6Var.h(null);
                        return true;
                }
            }
        });
        boolean N1 = gl.N1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (N1) {
            LinearLayout linearLayout = new LinearLayout(yk6Var.getParentActivity());
            linearLayout.setOrientation(0);
            ry7Var.setText(ve6.M0(2131750645, null));
            ry7Var2.setText(ve6.M0(2131748777, null));
            linearLayout.addView(ry7Var, uxe.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(ry7Var2, uxe.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                gl.F3(editTextBoldCursor2);
            }
        } else {
            ry7Var.setText(ve6.M0(2131750646, null));
            ry7Var2.setText(ve6.M0(2131748778, null));
            frameLayout2.addView(ry7Var, uxe.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(ry7Var2, uxe.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(ve6.M0(2131752545, "CancelRegistration"));
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        textView3.setPadding(0, gl.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, uxe.t(-2, -2, (ve6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final kj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                kj6 kj6Var = this.b;
                switch (b) {
                    case 0:
                        ri1 ri1Var2 = kj6Var.n;
                        r69 r69Var2 = kj6Var.K;
                        zq5 zq5Var2 = kj6Var.N;
                        if (kj6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zq5Var2.n(z, new zh6(kj6Var, (byte) 1), new o1(kj6Var, (byte) 26), 0);
                        kj6Var.M = false;
                        ri1Var2.setAnimation(r69Var2);
                        r69Var2.H(0);
                        r69Var2.K(43);
                        ri1Var2.d();
                        return;
                    default:
                        if (kj6Var.Q.W.getTag() == null) {
                            kj6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, uxe.r(-1, -1, 83));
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
        frameLayout3.addView(textView4, uxe.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        gs9.b(textView4);
        String M0 = ve6.M0(2131743842, "TermsOfServiceLogin");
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
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new vv5(this, photoSize2, photoSize, (byte) 24));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        yk6 yk6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
            String M0 = ve6.M0(2131742498, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(ve6.M0(2131744490, "Stop"), new ej6(this, (byte) 0));
            alertDialog$Builder.j(ve6.M0(2131751728, "Continue"), null);
            yk6Var.showDialog(hdVar);
            return false;
        }
        yk6Var.x1(true, true);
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
    public rh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return ve6.M0(2131742360, "YourName");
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
        yk6 yk6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = yk6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            yk6.D1(this.a, true);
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
        yk6Var.A1(0, true);
        i = ((e) yk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new hc((byte) 0), new fw4(this, (byte) 16), 10);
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
        gl.e3(new zh6(this, (byte) 3), yk6.A0);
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
            ae4.g(e, true);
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
        yk6 yk6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = yk6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            yk6Var.s0.serializeToStream(serializedData);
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
            this.s.addListener(new gd5(this, (byte) 15));
            this.s.start();
            return;
        }
        ri1Var.setAlpha(1.0f);
        ri1Var.setVisibility(0);
        si1Var.setAlpha(0.0f);
        si1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        yk6 yk6Var = this.Q;
        if (yk6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
        String M0 = ve6.M0(2131743843, "TermsOfService");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(ve6.M0(2131754712, "Accept"), new ej6(this, (byte) 1));
            alertDialog$Builder.g(ve6.M0(2131751561, "Decline"), new ej6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(ve6.M0(2131747550, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yk6Var.s0.text);
        a87.b(spannableStringBuilder, yk6Var.s0.entities, false, false, false, false, 0);
        hdVar.U = spannableStringBuilder;
        yk6Var.showDialog(hdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = ctb.G6;
        this.E.setTextColor(ctb.w0(null, i, false));
        int i2 = ctb.D6;
        this.w.setTextColor(ctb.w0(null, i2, false));
        int w0 = ctb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = ctb.l6;
        editTextBoldCursor.setCursorColor(ctb.w0(null, i3, false));
        int w02 = ctb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(ctb.w0(null, i3, false));
        this.x.setTextColor(ctb.w0(null, ctb.q6, false));
        int w03 = ctb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(ctb.w0(null, ctb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void H(float f) {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
