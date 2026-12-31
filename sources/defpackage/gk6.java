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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gk6 extends iqa implements gr5 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final a79 O;
    public final a79 P;
    public boolean Q;
    public final hr5 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final tl6 U;
    public final m08 a;
    public final m08 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final jd0 e;
    public final nd0 f;
    public final i91 h;
    public final aj1 n;
    public final bj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public gk6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        int i2;
        float f;
        this.U = tl6Var;
        this.N = false;
        this.Q = true;
        setOrientation(1);
        hr5 hr5Var = new hr5(0, false, false);
        this.R = hr5Var;
        hr5Var.L = true;
        hr5Var.N = false;
        hr5Var.K = false;
        hr5Var.O = false;
        hr5Var.a = tl6Var;
        hr5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, g2i.r(78, 78, 1));
        nd0 nd0Var = new nd0((wue) null);
        this.f = nd0Var;
        jd0 jd0Var = new jd0((byte) 8, context, this);
        this.e = jd0Var;
        jd0Var.setRoundRadius(pm.M(64.0f));
        nd0Var.f(13);
        nd0Var.j(5L, null, null, null);
        jd0Var.setImageDrawable(nd0Var);
        frameLayout.addView(jd0Var, g2i.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        i91 i91Var = new i91(this, context, paint, (byte) 14);
        this.h = i91Var;
        frameLayout.addView(i91Var, g2i.c(-1.0f, -1));
        i91Var.setOnClickListener(new View.OnClickListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        aj1 aj1Var = gk6Var.n;
                        a79 a79Var = gk6Var.O;
                        hr5 hr5Var2 = gk6Var.R;
                        if (gk6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hr5Var2.n(z, new si6(gk6Var, (byte) 1), new n1(gk6Var, (byte) 26), 0);
                        gk6Var.Q = false;
                        aj1Var.setAnimation(a79Var);
                        a79Var.I(0);
                        a79Var.L(43);
                        aj1Var.d();
                        return;
                    default:
                        if (gk6Var.U.Z.getTag() == null) {
                            gk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        a79 a79Var = new a79(2131623959, pm.M(70.0f), pm.M(70.0f), false, null);
        this.O = a79Var;
        this.P = new a79(2131623967, pm.M(70.0f), pm.M(70.0f), false, null);
        aj1 aj1Var = new aj1((byte) 5, context, this);
        this.n = aj1Var;
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        aj1Var.setAnimation(a79Var);
        aj1Var.setEnabled(false);
        aj1Var.setClickable(false);
        frameLayout.addView(aj1Var, g2i.c(-1.0f, -1));
        aj1Var.addOnAttachStateChangeListener(new fk6(this));
        bj1 bj1Var = new bj1(this, context, (byte) 2);
        this.r = bj1Var;
        bj1Var.setSize(pm.M(30.0f));
        bj1Var.setProgressColor(-1);
        frameLayout.addView(bj1Var, g2i.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(rf6.M0(2131745869, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, g2i.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(rf6.M0(2131745870, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, g2i.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, g2i.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        m08 m08Var = new m08(context, null);
        this.a = m08Var;
        m08Var.setText(rf6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        m08 m08Var2 = gk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        m08Var2.b(f2, f2, true);
                        return;
                    default:
                        m08 m08Var3 = gk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        m08Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        gk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        gk6Var.h(null);
                        return true;
                }
            }
        });
        m08 m08Var2 = new m08(context, null);
        this.b = m08Var2;
        m08Var2.setText(rf6.M0(2131748668, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        m08 m08Var22 = gk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        m08Var22.b(f2, f2, true);
                        return;
                    default:
                        m08 m08Var3 = gk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        m08Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        m08Var2.e(editTextBoldCursor2);
        m08Var2.addView(editTextBoldCursor2, g2i.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        gk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        gk6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = pm.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(tl6Var.getParentActivity());
            linearLayout.setOrientation(0);
            m08Var.setText(rf6.M0(2131750611, null));
            m08Var2.setText(rf6.M0(2131748667, null));
            linearLayout.addView(m08Var, g2i.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(m08Var2, g2i.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                pm.J3(editTextBoldCursor2);
            }
        } else {
            m08Var.setText(rf6.M0(2131750612, null));
            m08Var2.setText(rf6.M0(2131748668, null));
            frameLayout2.addView(m08Var, g2i.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(m08Var2, g2i.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(rf6.M0(2131752515, "CancelRegistration"));
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        textView3.setPadding(0, pm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView3, g2i.t(-2, -2, i2 | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final gk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                gk6 gk6Var = this.b;
                switch (b) {
                    case 0:
                        aj1 aj1Var2 = gk6Var.n;
                        a79 a79Var2 = gk6Var.O;
                        hr5 hr5Var2 = gk6Var.R;
                        if (gk6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hr5Var2.n(z, new si6(gk6Var, (byte) 1), new n1(gk6Var, (byte) 26), 0);
                        gk6Var.Q = false;
                        aj1Var2.setAnimation(a79Var2);
                        a79Var2.I(0);
                        a79Var2.L(43);
                        aj1Var2.d();
                        return;
                    default:
                        if (gk6Var.U.Z.getTag() == null) {
                            gk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, g2i.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new lm((byte) 0));
        if (pm.Q1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(pm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, g2i.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        c27.r(textView4);
        String M0 = rf6.M0(2131743610, "TermsOfServiceLogin");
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
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new dk6(this, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        tl6 tl6Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
            String M0 = rf6.M0(2131742257, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131754033, "AreYouSureRegistration");
            alertDialog$Builder.g(rf6.M0(2131744259, "Stop"), new zj6(this, (byte) 0));
            alertDialog$Builder.j(rf6.M0(2131751694, "Continue"), null);
            tl6Var.showDialog(bfVar);
            return false;
        }
        tl6Var.O1(true, true);
        this.N = false;
        this.M = null;
        return true;
    }

    @Override
    public final void d() {
        this.N = false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return rf6.M0(2131742119, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        boolean z;
        int i;
        if (this.N) {
            return;
        }
        tl6 tl6Var = this.U;
        okd okdVar = tl6Var.y0;
        if (okdVar != null && okdVar.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            tl6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z2 = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z2) {
            ?? tLMethod = new TLMethod();
            tLMethod.first_name = editTextBoldCursor.getText().toString();
            tLMethod.last_name = editTextBoldCursor2.getText().toString();
            z = tLMethod;
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.auto_code_entry = this.L;
            tLMethod2.phone_code_hash = this.J;
            tLMethod2.phone_number = this.I;
            tLMethod2.first_name = editTextBoldCursor.getText().toString();
            tLMethod2.last_name = editTextBoldCursor2.getText().toString();
            z = tLMethod2;
        }
        tl6Var.R1(0, true);
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(z, new mc((byte) 0), new tw4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(pm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            pm.J3(editTextBoldCursor);
        }
        pm.i3(new si6(this, (byte) 3), tl6.G0);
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
                this.U.y0 = okd.a(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
        tl6 tl6Var = this.U;
        okd okdVar = tl6Var.y0;
        if (okdVar != null) {
            SerializedData serializedData = new SerializedData(okdVar.getObjectSize());
            tl6Var.y0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(pm.G).start();
    }

    public final void o(boolean z) {
        aj1 aj1Var = this.n;
        if (aj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        bj1 bj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            aj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(aj1Var, property, 1.0f), ObjectAnimator.ofFloat(bj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new qg4(this, (byte) 25));
            this.s.start();
            return;
        }
        aj1Var.setAlpha(1.0f);
        aj1Var.setVisibility(0);
        bj1Var.setAlpha(0.0f);
        bj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        tl6 tl6Var = this.U;
        if (tl6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
        String M0 = rf6.M0(2131743611, "TermsOfService");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (z) {
            alertDialog$Builder.j(rf6.M0(2131754712, "Accept"), new zj6(this, (byte) 1));
            alertDialog$Builder.g(rf6.M0(2131751527, "Decline"), new zj6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tl6Var.y0.text);
        z77.b(spannableStringBuilder, tl6Var.y0.entities, false, false, false, false, 0);
        bfVar.X = spannableStringBuilder;
        tl6Var.showDialog(bfVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = ave.A6;
        this.H.setTextColor(ave.v0(null, i, false));
        int i2 = ave.x6;
        this.w.setTextColor(ave.v0(null, i2, false));
        int v0 = ave.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = ave.f6;
        editTextBoldCursor.setCursorColor(ave.v0(null, i3, false));
        int v02 = ave.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(ave.v0(null, i3, false));
        this.x.setTextColor(ave.v0(null, ave.k6, false));
        int v03 = ave.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(ave.v0(null, ave.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
