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
public final class vm6 extends pwa implements fu5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final ab9 K;
    public final ab9 L;
    public boolean M;
    public final gu5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final io6 Q;
    public final t28 a;
    public final t28 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final vc0 e;
    public final ad0 f;
    public final n91 h;
    public final oj1 n;
    public final pj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public vm6(io6 io6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = io6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        gu5 gu5Var = new gu5(0, false, false);
        this.N = gu5Var;
        gu5Var.I = true;
        gu5Var.K = false;
        gu5Var.H = false;
        gu5Var.L = false;
        gu5Var.a = io6Var;
        gu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, x2f.r(78, 78, 1));
        ad0 ad0Var = new ad0((rxb) null);
        this.f = ad0Var;
        vc0 vc0Var = new vc0((byte) 7, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(bm.M(64.0f));
        ad0Var.f(13);
        ad0Var.j(5L, null, null, null);
        vc0Var.setImageDrawable(ad0Var);
        frameLayout.addView(vc0Var, x2f.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        n91 n91Var = new n91(this, context, paint, (byte) 13);
        this.h = n91Var;
        frameLayout.addView(n91Var, x2f.c(-1.0f, -1));
        n91Var.setOnClickListener(new View.OnClickListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        oj1 oj1Var = vm6Var.n;
                        ab9 ab9Var = vm6Var.K;
                        gu5 gu5Var2 = vm6Var.N;
                        if (vm6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gu5Var2.n(z, new jl6(vm6Var, (byte) 1), new o1(vm6Var, (byte) 26), 0);
                        vm6Var.M = false;
                        oj1Var.setAnimation(ab9Var);
                        ab9Var.I(0);
                        ab9Var.L(43);
                        oj1Var.d();
                        return;
                    default:
                        if (vm6Var.Q.W.getTag() == null) {
                            vm6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        ab9 ab9Var = new ab9(2131623959, bm.M(70.0f), bm.M(70.0f), false, null);
        this.K = ab9Var;
        this.L = new ab9(2131623967, bm.M(70.0f), bm.M(70.0f), false, null);
        oj1 oj1Var = new oj1((byte) 4, context, this);
        this.n = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setAnimation(ab9Var);
        oj1Var.setEnabled(false);
        oj1Var.setClickable(false);
        frameLayout.addView(oj1Var, x2f.c(-1.0f, -1));
        oj1Var.addOnAttachStateChangeListener(new um6(this));
        pj1 pj1Var = new pj1(this, context, (byte) 2);
        this.r = pj1Var;
        pj1Var.setSize(bm.M(30.0f));
        pj1Var.setProgressColor(-1);
        frameLayout.addView(pj1Var, x2f.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(fi6.M0(2131745980, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, x2f.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(fi6.M0(2131745981, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, x2f.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, x2f.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        t28 t28Var = new t28(context, null);
        this.a = t28Var;
        t28Var.setText(fi6.M0(2131750648, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        t28 t28Var2 = vm6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        t28Var2.b(f2, f2, true);
                        return;
                    default:
                        t28 t28Var3 = vm6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        t28Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        t28Var.e(editTextBoldCursor);
        t28Var.addView(editTextBoldCursor, x2f.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        vm6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        vm6Var.h(null);
                        return true;
                }
            }
        });
        t28 t28Var2 = new t28(context, null);
        this.b = t28Var2;
        t28Var2.setText(fi6.M0(2131748750, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        t28 t28Var22 = vm6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        t28Var22.b(f2, f2, true);
                        return;
                    default:
                        t28 t28Var3 = vm6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        t28Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        t28Var2.e(editTextBoldCursor2);
        t28Var2.addView(editTextBoldCursor2, x2f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        vm6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        vm6Var.h(null);
                        return true;
                }
            }
        });
        boolean P1 = bm.P1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (P1) {
            LinearLayout linearLayout = new LinearLayout(io6Var.getParentActivity());
            linearLayout.setOrientation(0);
            t28Var.setText(fi6.M0(2131750647, null));
            t28Var2.setText(fi6.M0(2131748749, null));
            linearLayout.addView(t28Var, x2f.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(t28Var2, x2f.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                bm.H3(editTextBoldCursor2);
            }
        } else {
            t28Var.setText(fi6.M0(2131750648, null));
            t28Var2.setText(fi6.M0(2131748750, null));
            frameLayout2.addView(t28Var, x2f.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(t28Var2, x2f.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(fi6.M0(2131752547, "CancelRegistration"));
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        textView3.setPadding(0, bm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, x2f.t(-2, -2, (fi6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final vm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                vm6 vm6Var = this.b;
                switch (b) {
                    case 0:
                        oj1 oj1Var2 = vm6Var.n;
                        ab9 ab9Var2 = vm6Var.K;
                        gu5 gu5Var2 = vm6Var.N;
                        if (vm6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gu5Var2.n(z, new jl6(vm6Var, (byte) 1), new o1(vm6Var, (byte) 26), 0);
                        vm6Var.M = false;
                        oj1Var2.setAnimation(ab9Var2);
                        ab9Var2.I(0);
                        ab9Var2.L(43);
                        oj1Var2.d();
                        return;
                    default:
                        if (vm6Var.Q.W.getTag() == null) {
                            vm6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, x2f.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new xl((byte) 0));
        if (bm.P1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, x2f.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        ym9.e(textView4);
        String M0 = fi6.M0(2131743753, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new j41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new pz5(this, photoSize2, photoSize, (byte) 26));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        io6 io6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
            String M0 = fi6.M0(2131742405, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(fi6.M0(2131744401, "Stop"), new pm6(this, (byte) 0));
            alertDialog$Builder.j(fi6.M0(2131751730, "Continue"), null);
            io6Var.showDialog(deVar);
            return false;
        }
        io6Var.z1(true, true);
        this.J = false;
        this.I = null;
        return true;
    }

    @Override
    public final void d() {
        this.J = false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public vl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return fi6.M0(2131742267, "YourName");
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
        io6 io6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = io6Var.u0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            io6.F1(this.a, true);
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
        io6Var.C1(0, true);
        i = ((e) io6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new tc((byte) 0), new ey4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(bm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            bm.H3(editTextBoldCursor);
        }
        bm.g3(new jl6(this, (byte) 3), io6.C0);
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
                this.Q.u0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
        io6 io6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = io6Var.u0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            io6Var.u0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(bm.G).start();
    }

    public final void o(boolean z) {
        oj1 oj1Var = this.n;
        if (oj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        pj1 pj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            oj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var, property, 1.0f), ObjectAnimator.ofFloat(pj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new nx4(this, (byte) 22));
            this.s.start();
            return;
        }
        oj1Var.setAlpha(1.0f);
        oj1Var.setVisibility(0);
        pj1Var.setAlpha(0.0f);
        pj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        io6 io6Var = this.Q;
        if (io6Var.u0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
        String M0 = fi6.M0(2131743754, "TermsOfService");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (z) {
            alertDialog$Builder.j(fi6.M0(2131754712, "Accept"), new pm6(this, (byte) 1));
            alertDialog$Builder.g(fi6.M0(2131751563, "Decline"), new pm6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(fi6.M0(2131747473, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(io6Var.u0.text);
        xa7.b(spannableStringBuilder, io6Var.u0.entities, false, false, false, false, 0);
        deVar.U = spannableStringBuilder;
        io6Var.showDialog(deVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = vxb.A6;
        this.E.setTextColor(vxb.v0(null, i, false));
        int i2 = vxb.x6;
        this.w.setTextColor(vxb.v0(null, i2, false));
        int v0 = vxb.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = vxb.f6;
        editTextBoldCursor.setCursorColor(vxb.v0(null, i3, false));
        int v02 = vxb.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(vxb.v0(null, i3, false));
        this.x.setTextColor(vxb.v0(null, vxb.k6, false));
        int v03 = vxb.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(vxb.v0(null, vxb.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean y() {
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
