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
public final class nn6 extends uya implements uu5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public boolean I;
    public Bundle J;
    public boolean K;
    public final cd9 L;
    public final cd9 M;
    public boolean N;
    public final vu5 O;
    public TLRPC.FileLocation P;
    public TLRPC.FileLocation Q;
    public final cp6 R;
    public final n48 a;
    public final n48 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final vc0 e;
    public final ad0 f;
    public final k91 h;
    public final lj1 n;
    public final mj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public nn6(cp6 cp6Var, Context context) {
        super(context);
        int i;
        float f;
        this.R = cp6Var;
        this.K = false;
        this.N = true;
        setOrientation(1);
        vu5 vu5Var = new vu5(0, false, false);
        this.O = vu5Var;
        vu5Var.I = true;
        vu5Var.K = false;
        vu5Var.H = false;
        vu5Var.L = false;
        vu5Var.a = cp6Var;
        vu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, o6f.r(78, 78, 1));
        ad0 ad0Var = new ad0((k0c) null);
        this.f = ad0Var;
        vc0 vc0Var = new vc0((byte) 7, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(bm.M(64.0f));
        ad0Var.f(13);
        ad0Var.j(5L, null, null, null);
        vc0Var.setImageDrawable(ad0Var);
        frameLayout.addView(vc0Var, o6f.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, (byte) 13);
        this.h = k91Var;
        frameLayout.addView(k91Var, o6f.c(-1.0f, -1));
        k91Var.setOnClickListener(new View.OnClickListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        lj1 lj1Var = nn6Var.n;
                        cd9 cd9Var = nn6Var.L;
                        vu5 vu5Var2 = nn6Var.O;
                        if (nn6Var.P != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vu5Var2.n(z, new am6(nn6Var, (byte) 1), new o1(nn6Var, (byte) 26), 0);
                        nn6Var.N = false;
                        lj1Var.setAnimation(cd9Var);
                        cd9Var.I(0);
                        cd9Var.L(43);
                        lj1Var.d();
                        return;
                    default:
                        if (nn6Var.R.W.getTag() == null) {
                            nn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        cd9 cd9Var = new cd9(2131623959, bm.M(70.0f), bm.M(70.0f), false, null);
        this.L = cd9Var;
        this.M = new cd9(2131623967, bm.M(70.0f), bm.M(70.0f), false, null);
        lj1 lj1Var = new lj1((byte) 4, context, this);
        this.n = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setAnimation(cd9Var);
        lj1Var.setEnabled(false);
        lj1Var.setClickable(false);
        frameLayout.addView(lj1Var, o6f.c(-1.0f, -1));
        lj1Var.addOnAttachStateChangeListener(new mn6(this));
        mj1 mj1Var = new mj1(this, context, (byte) 2);
        this.r = mj1Var;
        mj1Var.setSize(bm.M(30.0f));
        mj1Var.setProgressColor(-1);
        frameLayout.addView(mj1Var, o6f.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(wi6.M0(2131745930, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, o6f.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(wi6.M0(2131745931, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, o6f.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, o6f.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        n48 n48Var = new n48(context, null);
        this.a = n48Var;
        n48Var.setText(wi6.M0(2131750645, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        n48 n48Var2 = nn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        n48Var2.b(f2, f2, true);
                        return;
                    default:
                        n48 n48Var3 = nn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        n48Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        n48Var.e(editTextBoldCursor);
        n48Var.addView(editTextBoldCursor, o6f.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        nn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        nn6Var.h(null);
                        return true;
                }
            }
        });
        n48 n48Var2 = new n48(context, null);
        this.b = n48Var2;
        n48Var2.setText(wi6.M0(2131748701, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        n48 n48Var22 = nn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        n48Var22.b(f2, f2, true);
                        return;
                    default:
                        n48 n48Var3 = nn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        n48Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        n48Var2.e(editTextBoldCursor2);
        n48Var2.addView(editTextBoldCursor2, o6f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        nn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        nn6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = bm.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(cp6Var.getParentActivity());
            linearLayout.setOrientation(0);
            n48Var.setText(wi6.M0(2131750644, null));
            n48Var2.setText(wi6.M0(2131748700, null));
            linearLayout.addView(n48Var, o6f.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(n48Var2, o6f.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                bm.I3(editTextBoldCursor2);
            }
        } else {
            n48Var.setText(wi6.M0(2131750645, null));
            n48Var2.setText(wi6.M0(2131748701, null));
            frameLayout2.addView(n48Var, o6f.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(n48Var2, o6f.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(wi6.M0(2131752547, "CancelRegistration"));
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        textView3.setPadding(0, bm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, o6f.t(-2, -2, (wi6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final nn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                nn6 nn6Var = this.b;
                switch (b) {
                    case 0:
                        lj1 lj1Var2 = nn6Var.n;
                        cd9 cd9Var2 = nn6Var.L;
                        vu5 vu5Var2 = nn6Var.O;
                        if (nn6Var.P != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vu5Var2.n(z, new am6(nn6Var, (byte) 1), new o1(nn6Var, (byte) 26), 0);
                        nn6Var.N = false;
                        lj1Var2.setAnimation(cd9Var2);
                        cd9Var2.I(0);
                        cd9Var2.L(43);
                        lj1Var2.d();
                        return;
                    default:
                        if (nn6Var.R.W.getTag() == null) {
                            nn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, o6f.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new xl((byte) 0));
        if (bm.Q1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, o6f.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        on9.b(textView4);
        String M0 = wi6.M0(2131743674, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new g41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new sz5(this, photoSize2, photoSize, (byte) 28));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        cp6 cp6Var = this.R;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
            String M0 = wi6.M0(2131742322, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(wi6.M0(2131744322, "Stop"), new hn6(this, (byte) 0));
            alertDialog$Builder.j(wi6.M0(2131751727, "Continue"), null);
            cp6Var.showDialog(deVar);
            return false;
        }
        cp6Var.H1(true, true);
        this.K = false;
        this.J = null;
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e() {
        this.K = false;
    }

    @Override
    public rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131742184, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        TLMethod_auth_signUp tLMethod_auth_signUp;
        int i;
        if (this.K) {
            return;
        }
        cp6 cp6Var = this.R;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = cp6Var.v0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            cp6.N1(this.a, true);
            return;
        }
        this.K = true;
        boolean z = this.H;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLMethod_auth_firebasePnvSignUp tLMethod_auth_firebasePnvSignUp = new TLMethod_auth_firebasePnvSignUp();
            tLMethod_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tLMethod_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tLMethod_auth_signUp = tLMethod_auth_firebasePnvSignUp;
        } else {
            TLMethod_auth_signUp tLMethod_auth_signUp2 = new TLMethod_auth_signUp();
            tLMethod_auth_signUp2.auto_code_entry = this.I;
            tLMethod_auth_signUp2.phone_code_hash = this.G;
            tLMethod_auth_signUp2.phone_number = this.F;
            tLMethod_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tLMethod_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tLMethod_auth_signUp = tLMethod_auth_signUp2;
        }
        cp6Var.K1(0, true);
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_signUp, new tc((byte) 0), new ny4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.R.f) {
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
            bm.I3(editTextBoldCursor);
        }
        bm.h3(new am6(this, (byte) 3), cp6.D0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.J = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.R.v0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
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
        cp6 cp6Var = this.R;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = cp6Var.v0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            cp6Var.v0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.J;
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
        this.I = bundle.getBoolean("autoCodeEntry");
        this.J = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(bm.G).start();
    }

    public final void o(boolean z) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        mj1 mj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            lj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var, property, 1.0f), ObjectAnimator.ofFloat(mj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new xx4(this, (byte) 22));
            this.s.start();
            return;
        }
        lj1Var.setAlpha(1.0f);
        lj1Var.setVisibility(0);
        mj1Var.setAlpha(0.0f);
        mj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        cp6 cp6Var = this.R;
        if (cp6Var.v0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
        String M0 = wi6.M0(2131743675, "TermsOfService");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (z) {
            alertDialog$Builder.j(wi6.M0(2131754712, "Accept"), new hn6(this, (byte) 1));
            alertDialog$Builder.g(wi6.M0(2131751560, "Decline"), new hn6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(wi6.M0(2131747424, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cp6Var.v0.text);
        fc7.b(spannableStringBuilder, cp6Var.v0.entities, false, false, false, false, 0);
        deVar.U = spannableStringBuilder;
        cp6Var.showDialog(deVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = p0c.A6;
        this.E.setTextColor(p0c.v0(null, i, false));
        int i2 = p0c.x6;
        this.w.setTextColor(p0c.v0(null, i2, false));
        int v0 = p0c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = p0c.f6;
        editTextBoldCursor.setCursorColor(p0c.v0(null, i3, false));
        int v02 = p0c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(p0c.v0(null, i3, false));
        this.x.setTextColor(p0c.v0(null, p0c.k6, false));
        int v03 = p0c.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(p0c.v0(null, p0c.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
