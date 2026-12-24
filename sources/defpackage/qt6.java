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
public final class qt6 extends o6b implements l06 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final vj9 O;
    public final vj9 P;
    public boolean Q;
    public final m06 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final ev6 U;
    public final ab8 a;
    public final ab8 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final ge0 e;
    public final le0 f;
    public final eb1 h;
    public final hl1 n;
    public final il1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public qt6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        float f;
        this.U = ev6Var;
        this.N = false;
        this.Q = true;
        setOrientation(1);
        m06 m06Var = new m06(0, false, false);
        this.R = m06Var;
        m06Var.L = true;
        m06Var.N = false;
        m06Var.K = false;
        m06Var.O = false;
        m06Var.a = ev6Var;
        m06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, mgf.r(78, 78, 1));
        le0 le0Var = new le0((h8c) null);
        this.f = le0Var;
        ge0 ge0Var = new ge0((byte) 7, context, this);
        this.e = ge0Var;
        ge0Var.setRoundRadius(cn.M(64.0f));
        le0Var.f(13);
        le0Var.j(5L, null, null, null);
        ge0Var.setImageDrawable(le0Var);
        frameLayout.addView(ge0Var, mgf.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        eb1 eb1Var = new eb1(this, context, paint, (byte) 13);
        this.h = eb1Var;
        frameLayout.addView(eb1Var, mgf.c(-1.0f, -1));
        eb1Var.setOnClickListener(new View.OnClickListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        hl1 hl1Var = qt6Var.n;
                        vj9 vj9Var = qt6Var.O;
                        m06 m06Var2 = qt6Var.R;
                        if (qt6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        m06Var2.n(z, new cs6(qt6Var, (byte) 1), new n1(qt6Var, (byte) 26), 0);
                        qt6Var.Q = false;
                        hl1Var.setAnimation(vj9Var);
                        vj9Var.I(0);
                        vj9Var.L(43);
                        hl1Var.d();
                        return;
                    default:
                        if (qt6Var.U.Z.getTag() == null) {
                            qt6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        vj9 vj9Var = new vj9(2131623959, cn.M(70.0f), cn.M(70.0f), false, null);
        this.O = vj9Var;
        this.P = new vj9(2131623967, cn.M(70.0f), cn.M(70.0f), false, null);
        hl1 hl1Var = new hl1((byte) 4, context, this);
        this.n = hl1Var;
        hl1Var.setScaleType(ImageView.ScaleType.CENTER);
        hl1Var.setAnimation(vj9Var);
        hl1Var.setEnabled(false);
        hl1Var.setClickable(false);
        frameLayout.addView(hl1Var, mgf.c(-1.0f, -1));
        hl1Var.addOnAttachStateChangeListener(new pt6(this));
        il1 il1Var = new il1(this, context, (byte) 2);
        this.r = il1Var;
        il1Var.setSize(cn.M(30.0f));
        il1Var.setProgressColor(-1);
        frameLayout.addView(il1Var, mgf.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(xo6.M0(2131745899, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, mgf.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(xo6.M0(2131745900, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, mgf.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, mgf.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        ab8 ab8Var = new ab8(context, null);
        this.a = ab8Var;
        ab8Var.setText(xo6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        ab8 ab8Var2 = qt6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ab8Var2.b(f2, f2, true);
                        return;
                    default:
                        ab8 ab8Var3 = qt6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ab8Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        ab8Var.e(editTextBoldCursor);
        ab8Var.addView(editTextBoldCursor, mgf.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        qt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        qt6Var.h(null);
                        return true;
                }
            }
        });
        ab8 ab8Var2 = new ab8(context, null);
        this.b = ab8Var2;
        ab8Var2.setText(xo6.M0(2131748668, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cn.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        ab8 ab8Var22 = qt6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ab8Var22.b(f2, f2, true);
                        return;
                    default:
                        ab8 ab8Var3 = qt6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        ab8Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        ab8Var2.e(editTextBoldCursor2);
        ab8Var2.addView(editTextBoldCursor2, mgf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        qt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        qt6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = cn.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(ev6Var.getParentActivity());
            linearLayout.setOrientation(0);
            ab8Var.setText(xo6.M0(2131750611, null));
            ab8Var2.setText(xo6.M0(2131748667, null));
            linearLayout.addView(ab8Var, mgf.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(ab8Var2, mgf.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                cn.I3(editTextBoldCursor2);
            }
        } else {
            ab8Var.setText(xo6.M0(2131750612, null));
            ab8Var2.setText(xo6.M0(2131748668, null));
            frameLayout2.addView(ab8Var, mgf.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(ab8Var2, mgf.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(xo6.M0(2131752515, "CancelRegistration"));
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        textView3.setPadding(0, cn.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, mgf.t(-2, -2, (xo6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final qt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                qt6 qt6Var = this.b;
                switch (b) {
                    case 0:
                        hl1 hl1Var2 = qt6Var.n;
                        vj9 vj9Var2 = qt6Var.O;
                        m06 m06Var2 = qt6Var.R;
                        if (qt6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        m06Var2.n(z, new cs6(qt6Var, (byte) 1), new n1(qt6Var, (byte) 26), 0);
                        qt6Var.Q = false;
                        hl1Var2.setAnimation(vj9Var2);
                        vj9Var2.I(0);
                        vj9Var2.L(43);
                        hl1Var2.d();
                        return;
                    default:
                        if (qt6Var.U.Z.getTag() == null) {
                            qt6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, mgf.r(-1, -1, 83));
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
        frameLayout3.addView(textView4, mgf.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        xh8.n(textView4);
        String M0 = xo6.M0(2131743643, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new a61(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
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
        cn.g3(new k56(this, photoSize2, photoSize, (byte) 29));
    }

    @Override
    public final boolean c(boolean z) {
        ev6 ev6Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
            String M0 = xo6.M0(2131742291, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131754033, "AreYouSureRegistration");
            alertDialog$Builder.g(xo6.M0(2131744291, "Stop"), new jt6(this, (byte) 0));
            alertDialog$Builder.j(xo6.M0(2131751694, "Continue"), null);
            ev6Var.showDialog(efVar);
            return false;
        }
        ev6Var.O1(true, true);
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
    public du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return xo6.M0(2131742153, "YourName");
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
        ev6 ev6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ev6Var.y0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            ev6.U1(this.a, true);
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
        ev6Var.R1(0, true);
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_signUp, new oc((byte) 0), new o35(this, (byte) 16), 10);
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
        cn.h3(new cs6(this, (byte) 3), ev6.G0);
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
            tk4.g(e, true);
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
        ev6 ev6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ev6Var.y0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            ev6Var.y0.serializeToStream(serializedData);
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
        hl1 hl1Var = this.n;
        if (hl1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        il1 il1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            hl1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(hl1Var, property, 1.0f), ObjectAnimator.ofFloat(il1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new so4(this, (byte) 24));
            this.s.start();
            return;
        }
        hl1Var.setAlpha(1.0f);
        hl1Var.setVisibility(0);
        il1Var.setAlpha(0.0f);
        il1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        ev6 ev6Var = this.U;
        if (ev6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
        String M0 = xo6.M0(2131743644, "TermsOfService");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (z) {
            alertDialog$Builder.j(xo6.M0(2131754712, "Accept"), new jt6(this, (byte) 1));
            alertDialog$Builder.g(xo6.M0(2131751527, "Decline"), new jt6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(xo6.M0(2131747393, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ev6Var.y0.text);
        fi7.b(spannableStringBuilder, ev6Var.y0.entities, false, false, false, false, 0);
        efVar.X = spannableStringBuilder;
        ev6Var.showDialog(efVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = l8c.A6;
        this.H.setTextColor(l8c.v0(null, i, false));
        int i2 = l8c.x6;
        this.w.setTextColor(l8c.v0(null, i2, false));
        int v0 = l8c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = l8c.f6;
        editTextBoldCursor.setCursorColor(l8c.v0(null, i3, false));
        int v02 = l8c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(l8c.v0(null, i3, false));
        this.x.setTextColor(l8c.v0(null, l8c.k6, false));
        int v03 = l8c.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(l8c.v0(null, l8c.D6, false));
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
