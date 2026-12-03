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
public final class fk6 extends vsa implements tr5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final l79 K;
    public final l79 L;
    public boolean M;
    public final ur5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final tl6 Q;
    public final iz7 a;
    public final iz7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final kc0 e;
    public final pc0 f;
    public final z81 h;
    public final fj1 n;
    public final gj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public fk6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = tl6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        ur5 ur5Var = new ur5(0, false, false);
        this.N = ur5Var;
        ur5Var.I = true;
        ur5Var.K = false;
        ur5Var.H = false;
        ur5Var.L = false;
        ur5Var.a = tl6Var;
        ur5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, sye.r(78, 78, 1));
        pc0 pc0Var = new pc0((stb) null);
        this.f = pc0Var;
        kc0 kc0Var = new kc0((byte) 7, context, this);
        this.e = kc0Var;
        kc0Var.setRoundRadius(pl.M(64.0f));
        pc0Var.f(13);
        pc0Var.j(5L, null, null, null);
        kc0Var.setImageDrawable(pc0Var);
        frameLayout.addView(kc0Var, sye.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        z81 z81Var = new z81(this, context, paint, (byte) 14);
        this.h = z81Var;
        frameLayout.addView(z81Var, sye.c(-1.0f, -1));
        z81Var.setOnClickListener(new View.OnClickListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        fj1 fj1Var = fk6Var.n;
                        l79 l79Var = fk6Var.K;
                        ur5 ur5Var2 = fk6Var.N;
                        if (fk6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ur5Var2.n(z, new ui6(fk6Var, (byte) 1), new o1(fk6Var, (byte) 26), 0);
                        fk6Var.M = false;
                        fj1Var.setAnimation(l79Var);
                        l79Var.I(0);
                        l79Var.L(43);
                        fj1Var.d();
                        return;
                    default:
                        if (fk6Var.Q.W.getTag() == null) {
                            fk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        l79 l79Var = new l79(2131623959, pl.M(70.0f), pl.M(70.0f), false, null);
        this.K = l79Var;
        this.L = new l79(2131623967, pl.M(70.0f), pl.M(70.0f), false, null);
        fj1 fj1Var = new fj1((byte) 4, context, this);
        this.n = fj1Var;
        fj1Var.setScaleType(ImageView.ScaleType.CENTER);
        fj1Var.setAnimation(l79Var);
        fj1Var.setEnabled(false);
        fj1Var.setClickable(false);
        frameLayout.addView(fj1Var, sye.c(-1.0f, -1));
        fj1Var.addOnAttachStateChangeListener(new ek6(this));
        gj1 gj1Var = new gj1(this, context, (byte) 2);
        this.r = gj1Var;
        gj1Var.setSize(pl.M(30.0f));
        gj1Var.setProgressColor(-1);
        frameLayout.addView(gj1Var, sye.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(qf6.M0(2131746052, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pl.o());
        textView.setLineSpacing(pl.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, sye.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(qf6.M0(2131746053, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView2, sye.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, sye.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        iz7 iz7Var = new iz7(context, null);
        this.a = iz7Var;
        iz7Var.setText(qf6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        iz7 iz7Var2 = fk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var2.b(f2, f2, true);
                        return;
                    default:
                        iz7 iz7Var3 = fk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        iz7Var.e(editTextBoldCursor);
        iz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        fk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        fk6Var.h(null);
                        return true;
                }
            }
        });
        iz7 iz7Var2 = new iz7(context, null);
        this.b = iz7Var2;
        iz7Var2.setText(qf6.M0(2131748775, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        iz7 iz7Var22 = fk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var22.b(f2, f2, true);
                        return;
                    default:
                        iz7 iz7Var3 = fk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        iz7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        iz7Var2.e(editTextBoldCursor2);
        iz7Var2.addView(editTextBoldCursor2, sye.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        fk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        fk6Var.h(null);
                        return true;
                }
            }
        });
        boolean O1 = pl.O1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (O1) {
            LinearLayout linearLayout = new LinearLayout(tl6Var.getParentActivity());
            linearLayout.setOrientation(0);
            iz7Var.setText(qf6.M0(2131750645, null));
            iz7Var2.setText(qf6.M0(2131748774, null));
            linearLayout.addView(iz7Var, sye.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(iz7Var2, sye.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                pl.G3(editTextBoldCursor2);
            }
        } else {
            iz7Var.setText(qf6.M0(2131750646, null));
            iz7Var2.setText(qf6.M0(2131748775, null));
            frameLayout2.addView(iz7Var, sye.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(iz7Var2, sye.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(qf6.M0(2131752545, "CancelRegistration"));
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pl.M(2.0f), 1.0f);
        textView3.setPadding(0, pl.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, sye.t(-2, -2, (qf6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final fk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                fk6 fk6Var = this.b;
                switch (b) {
                    case 0:
                        fj1 fj1Var2 = fk6Var.n;
                        l79 l79Var2 = fk6Var.K;
                        ur5 ur5Var2 = fk6Var.N;
                        if (fk6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ur5Var2.n(z, new ui6(fk6Var, (byte) 1), new o1(fk6Var, (byte) 26), 0);
                        fk6Var.M = false;
                        fj1Var2.setAnimation(l79Var2);
                        l79Var2.I(0);
                        l79Var2.L(43);
                        fj1Var2.d();
                        return;
                    default:
                        if (fk6Var.Q.W.getTag() == null) {
                            fk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, sye.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new ll((byte) 0));
        if (pl.O1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(pl.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, sye.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        ys9.b(textView4);
        String M0 = qf6.M0(2131743834, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new z31(this, (byte) 8), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new qw5(this, photoSize2, photoSize, (byte) 24));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        tl6 tl6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
            String M0 = qf6.M0(2131742490, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(qf6.M0(2131744482, "Stop"), new zj6(this, (byte) 0));
            alertDialog$Builder.j(qf6.M0(2131751728, "Continue"), null);
            tl6Var.showDialog(qdVar);
            return false;
        }
        tl6Var.y1(true, true);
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
        return qf6.M0(2131742352, "YourName");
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
        tl6 tl6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = tl6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            tl6.E1(this.a, true);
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
        tl6Var.B1(0, true);
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new qc((byte) 0), new ax4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(pl.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            pl.G3(editTextBoldCursor);
        }
        pl.f3(new ui6(this, (byte) 3), tl6.A0);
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
        tl6 tl6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = tl6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            tl6Var.s0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(pl.G).start();
    }

    public final void o(boolean z) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        gj1 gj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            fj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fj1Var, property, 1.0f), ObjectAnimator.ofFloat(gj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new be5(this, (byte) 15));
            this.s.start();
            return;
        }
        fj1Var.setAlpha(1.0f);
        fj1Var.setVisibility(0);
        gj1Var.setAlpha(0.0f);
        gj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        tl6 tl6Var = this.Q;
        if (tl6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
        String M0 = qf6.M0(2131743835, "TermsOfService");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(qf6.M0(2131754712, "Accept"), new zj6(this, (byte) 1));
            alertDialog$Builder.g(qf6.M0(2131751561, "Decline"), new zj6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(qf6.M0(2131747545, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tl6Var.s0.text);
        u87.b(spannableStringBuilder, tl6Var.s0.entities, false, false, false, false, 0);
        qdVar.U = spannableStringBuilder;
        tl6Var.showDialog(qdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = wtb.G6;
        this.E.setTextColor(wtb.w0(null, i, false));
        int i2 = wtb.D6;
        this.w.setTextColor(wtb.w0(null, i2, false));
        int w0 = wtb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = wtb.l6;
        editTextBoldCursor.setCursorColor(wtb.w0(null, i3, false));
        int w02 = wtb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(wtb.w0(null, i3, false));
        this.x.setTextColor(wtb.w0(null, wtb.q6, false));
        int w03 = wtb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(wtb.w0(null, wtb.J6, false));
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
