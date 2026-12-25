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
import org.telegram.tlgen.TLMethod_auth_firebasePnvSignUp;
import org.telegram.tlgen.TLMethod_auth_signUp;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nt6 extends p5b implements h06 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final vi9 O;
    public final vi9 P;
    public boolean Q;
    public final i06 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final bv6 U;
    public final da8 a;
    public final da8 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final ge0 e;
    public final le0 f;
    public final cb1 h;
    public final fl1 n;
    public final gl1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public nt6(bv6 bv6Var, Context context) {
        super(context);
        int i;
        float f;
        this.U = bv6Var;
        this.N = false;
        this.Q = true;
        setOrientation(1);
        i06 i06Var = new i06(0, false, false);
        this.R = i06Var;
        i06Var.L = true;
        i06Var.N = false;
        i06Var.K = false;
        i06Var.O = false;
        i06Var.a = bv6Var;
        i06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, eff.r(78, 78, 1));
        le0 le0Var = new le0((z6c) null);
        this.f = le0Var;
        ge0 ge0Var = new ge0((byte) 7, context, this);
        this.e = ge0Var;
        ge0Var.setRoundRadius(cn.M(64.0f));
        le0Var.f(13);
        le0Var.j(5L, null, null, null);
        ge0Var.setImageDrawable(le0Var);
        frameLayout.addView(ge0Var, eff.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        cb1 cb1Var = new cb1(this, context, paint, (byte) 13);
        this.h = cb1Var;
        frameLayout.addView(cb1Var, eff.c(-1.0f, -1));
        cb1Var.setOnClickListener(new View.OnClickListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        fl1 fl1Var = nt6Var.n;
                        vi9 vi9Var = nt6Var.O;
                        i06 i06Var2 = nt6Var.R;
                        if (nt6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i06Var2.n(z, new zr6(nt6Var, (byte) 1), new n1(nt6Var, (byte) 26), 0);
                        nt6Var.Q = false;
                        fl1Var.setAnimation(vi9Var);
                        vi9Var.I(0);
                        vi9Var.L(43);
                        fl1Var.d();
                        return;
                    default:
                        if (nt6Var.U.Z.getTag() == null) {
                            nt6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        vi9 vi9Var = new vi9(2131623959, cn.M(70.0f), cn.M(70.0f), false, null);
        this.O = vi9Var;
        this.P = new vi9(2131623967, cn.M(70.0f), cn.M(70.0f), false, null);
        fl1 fl1Var = new fl1((byte) 4, context, this);
        this.n = fl1Var;
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        fl1Var.setAnimation(vi9Var);
        fl1Var.setEnabled(false);
        fl1Var.setClickable(false);
        frameLayout.addView(fl1Var, eff.c(-1.0f, -1));
        fl1Var.addOnAttachStateChangeListener(new mt6(this));
        gl1 gl1Var = new gl1(this, context, (byte) 2);
        this.r = gl1Var;
        gl1Var.setSize(cn.M(30.0f));
        gl1Var.setProgressColor(-1);
        frameLayout.addView(gl1Var, eff.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(uo6.M0(2131745902, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, eff.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(uo6.M0(2131745903, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, eff.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, eff.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        da8 da8Var = new da8(context, null);
        this.a = da8Var;
        da8Var.setText(uo6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        da8 da8Var2 = nt6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        da8Var2.b(f2, f2, true);
                        return;
                    default:
                        da8 da8Var3 = nt6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        da8Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        da8Var.e(editTextBoldCursor);
        da8Var.addView(editTextBoldCursor, eff.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        nt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        nt6Var.h(null);
                        return true;
                }
            }
        });
        da8 da8Var2 = new da8(context, null);
        this.b = da8Var2;
        da8Var2.setText(uo6.M0(2131748671, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cn.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        da8 da8Var22 = nt6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        da8Var22.b(f2, f2, true);
                        return;
                    default:
                        da8 da8Var3 = nt6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        da8Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        da8Var2.e(editTextBoldCursor2);
        da8Var2.addView(editTextBoldCursor2, eff.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        nt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        nt6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = cn.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(bv6Var.getParentActivity());
            linearLayout.setOrientation(0);
            da8Var.setText(uo6.M0(2131750611, null));
            da8Var2.setText(uo6.M0(2131748670, null));
            linearLayout.addView(da8Var, eff.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(da8Var2, eff.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                cn.I3(editTextBoldCursor2);
            }
        } else {
            da8Var.setText(uo6.M0(2131750612, null));
            da8Var2.setText(uo6.M0(2131748671, null));
            frameLayout2.addView(da8Var, eff.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(da8Var2, eff.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(uo6.M0(2131752515, "CancelRegistration"));
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        textView3.setPadding(0, cn.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, eff.t(-2, -2, (uo6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final nt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                nt6 nt6Var = this.b;
                switch (b) {
                    case 0:
                        fl1 fl1Var2 = nt6Var.n;
                        vi9 vi9Var2 = nt6Var.O;
                        i06 i06Var2 = nt6Var.R;
                        if (nt6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i06Var2.n(z, new zr6(nt6Var, (byte) 1), new n1(nt6Var, (byte) 26), 0);
                        nt6Var.Q = false;
                        fl1Var2.setAnimation(vi9Var2);
                        vi9Var2.I(0);
                        vi9Var2.L(43);
                        fl1Var2.d();
                        return;
                    default:
                        if (nt6Var.U.Z.getTag() == null) {
                            nt6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, eff.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new ym((byte) 0));
        if (cn.Q1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, eff.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        xg8.n(textView4);
        String M0 = uo6.M0(2131743646, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new y51(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new h56(this, photoSize2, photoSize, (byte) 29));
    }

    @Override
    public final boolean c(boolean z) {
        bv6 bv6Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
            String M0 = uo6.M0(2131742294, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131754033, "AreYouSureRegistration");
            alertDialog$Builder.g(uo6.M0(2131744294, "Stop"), new gt6(this, (byte) 0));
            alertDialog$Builder.j(uo6.M0(2131751694, "Continue"), null);
            bv6Var.showDialog(efVar);
            return false;
        }
        bv6Var.O1(true, true);
        this.N = false;
        this.M = null;
        return true;
    }

    @Override
    public final void d() {
        this.N = false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return uo6.M0(2131742156, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        TLMethod_auth_signUp tLMethod_auth_signUp;
        int i;
        if (this.N) {
            return;
        }
        bv6 bv6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = bv6Var.y0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            bv6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLMethod_auth_firebasePnvSignUp tLMethod_auth_firebasePnvSignUp = new TLMethod_auth_firebasePnvSignUp();
            tLMethod_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tLMethod_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tLMethod_auth_signUp = tLMethod_auth_firebasePnvSignUp;
        } else {
            TLMethod_auth_signUp tLMethod_auth_signUp2 = new TLMethod_auth_signUp();
            tLMethod_auth_signUp2.auto_code_entry = this.L;
            tLMethod_auth_signUp2.phone_code_hash = this.J;
            tLMethod_auth_signUp2.phone_number = this.I;
            tLMethod_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tLMethod_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tLMethod_auth_signUp = tLMethod_auth_signUp2;
        }
        bv6Var.R1(0, true);
        i = ((e) bv6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_signUp, new oc((byte) 0), new m35(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(cn.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            cn.I3(editTextBoldCursor);
        }
        cn.h3(new zr6(this, (byte) 3), bv6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.U.y0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        bv6 bv6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = bv6Var.y0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            bv6Var.y0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.M;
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
        this.I = bundle.getString("phoneFormated");
        this.J = bundle.getString("phoneHash");
        this.K = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.L = bundle.getBoolean("autoCodeEntry");
        this.M = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(cn.G).start();
    }

    public final void o(boolean z) {
        fl1 fl1Var = this.n;
        if (fl1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        gl1 gl1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            fl1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fl1Var, property, 1.0f), ObjectAnimator.ofFloat(gl1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new qo4(this, (byte) 24));
            this.s.start();
            return;
        }
        fl1Var.setAlpha(1.0f);
        fl1Var.setVisibility(0);
        gl1Var.setAlpha(0.0f);
        gl1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        bv6 bv6Var = this.U;
        if (bv6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
        String M0 = uo6.M0(2131743647, "TermsOfService");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (z) {
            alertDialog$Builder.j(uo6.M0(2131754712, "Accept"), new gt6(this, (byte) 1));
            alertDialog$Builder.g(uo6.M0(2131751527, "Decline"), new gt6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(uo6.M0(2131747396, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bv6Var.y0.text);
        qh7.b(spannableStringBuilder, bv6Var.y0.entities, false, false, false, false, 0);
        efVar.X = spannableStringBuilder;
        bv6Var.showDialog(efVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = d7c.A6;
        this.H.setTextColor(d7c.v0(null, i, false));
        int i2 = d7c.x6;
        this.w.setTextColor(d7c.v0(null, i2, false));
        int v0 = d7c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = d7c.f6;
        editTextBoldCursor.setCursorColor(d7c.v0(null, i3, false));
        int v02 = d7c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(d7c.v0(null, i3, false));
        this.x.setTextColor(d7c.v0(null, d7c.k6, false));
        int v03 = d7c.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(d7c.v0(null, d7c.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
