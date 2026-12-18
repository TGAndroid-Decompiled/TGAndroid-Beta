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
public final class fs6 extends r4b implements ez5 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public Bundle L;
    public boolean M;
    public final bi9 N;
    public final bi9 O;
    public boolean P;
    public final fz5 Q;
    public TLRPC.FileLocation R;
    public TLRPC.FileLocation S;
    public final ut6 T;
    public final l98 a;
    public final l98 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final gd0 e;
    public final ld0 f;
    public final ea1 h;
    public final ik1 n;
    public final jk1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public fs6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        float f;
        this.T = ut6Var;
        this.M = false;
        this.P = true;
        setOrientation(1);
        fz5 fz5Var = new fz5(0, false, false);
        this.Q = fz5Var;
        fz5Var.L = true;
        fz5Var.N = false;
        fz5Var.K = false;
        fz5Var.O = false;
        fz5Var.a = ut6Var;
        fz5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, zdf.r(78, 78, 1));
        ld0 ld0Var = new ld0((f6c) null);
        this.f = ld0Var;
        gd0 gd0Var = new gd0((byte) 7, context, this);
        this.e = gd0Var;
        gd0Var.setRoundRadius(cm.M(64.0f));
        ld0Var.f(13);
        ld0Var.j(5L, null, null, null);
        gd0Var.setImageDrawable(ld0Var);
        frameLayout.addView(gd0Var, zdf.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ea1 ea1Var = new ea1(this, context, paint, (byte) 13);
        this.h = ea1Var;
        frameLayout.addView(ea1Var, zdf.c(-1.0f, -1));
        ea1Var.setOnClickListener(new View.OnClickListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        ik1 ik1Var = fs6Var.n;
                        bi9 bi9Var = fs6Var.N;
                        fz5 fz5Var2 = fs6Var.Q;
                        if (fs6Var.R != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fz5Var2.n(z, new tq6(fs6Var, (byte) 1), new n1(fs6Var, (byte) 26), 0);
                        fs6Var.P = false;
                        ik1Var.setAnimation(bi9Var);
                        bi9Var.I(0);
                        bi9Var.L(43);
                        ik1Var.d();
                        return;
                    default:
                        if (fs6Var.T.Z.getTag() == null) {
                            fs6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        bi9 bi9Var = new bi9(2131623959, cm.M(70.0f), cm.M(70.0f), false, null);
        this.N = bi9Var;
        this.O = new bi9(2131623967, cm.M(70.0f), cm.M(70.0f), false, null);
        ik1 ik1Var = new ik1((byte) 4, context, this);
        this.n = ik1Var;
        ik1Var.setScaleType(ImageView.ScaleType.CENTER);
        ik1Var.setAnimation(bi9Var);
        ik1Var.setEnabled(false);
        ik1Var.setClickable(false);
        frameLayout.addView(ik1Var, zdf.c(-1.0f, -1));
        ik1Var.addOnAttachStateChangeListener(new es6(this));
        jk1 jk1Var = new jk1(this, context, (byte) 2);
        this.r = jk1Var;
        jk1Var.setSize(cm.M(30.0f));
        jk1Var.setProgressColor(-1);
        frameLayout.addView(jk1Var, zdf.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(on6.M0(2131745944, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cm.o());
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, zdf.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(on6.M0(2131745945, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, zdf.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        l98 l98Var = new l98(context, null);
        this.a = l98Var;
        l98Var.setText(on6.M0(2131750648, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        l98 l98Var2 = fs6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        l98Var2.b(f2, f2, true);
                        return;
                    default:
                        l98 l98Var3 = fs6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        l98Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(editTextBoldCursor, zdf.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        fs6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        fs6Var.h(null);
                        return true;
                }
            }
        });
        l98 l98Var2 = new l98(context, null);
        this.b = l98Var2;
        l98Var2.setText(on6.M0(2131748714, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        l98 l98Var22 = fs6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        l98Var22.b(f2, f2, true);
                        return;
                    default:
                        l98 l98Var3 = fs6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        l98Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        l98Var2.e(editTextBoldCursor2);
        l98Var2.addView(editTextBoldCursor2, zdf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        fs6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        fs6Var.h(null);
                        return true;
                }
            }
        });
        boolean P1 = cm.P1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (P1) {
            LinearLayout linearLayout = new LinearLayout(ut6Var.getParentActivity());
            linearLayout.setOrientation(0);
            l98Var.setText(on6.M0(2131750647, null));
            l98Var2.setText(on6.M0(2131748713, null));
            linearLayout.addView(l98Var, zdf.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(l98Var2, zdf.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                cm.H3(editTextBoldCursor2);
            }
        } else {
            l98Var.setText(on6.M0(2131750648, null));
            l98Var2.setText(on6.M0(2131748714, null));
            frameLayout2.addView(l98Var, zdf.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(l98Var2, zdf.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(on6.M0(2131752547, "CancelRegistration"));
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cm.M(2.0f), 1.0f);
        textView3.setPadding(0, cm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, zdf.t(-2, -2, (on6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final fs6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                fs6 fs6Var = this.b;
                switch (b) {
                    case 0:
                        ik1 ik1Var2 = fs6Var.n;
                        bi9 bi9Var2 = fs6Var.N;
                        fz5 fz5Var2 = fs6Var.Q;
                        if (fs6Var.R != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fz5Var2.n(z, new tq6(fs6Var, (byte) 1), new n1(fs6Var, (byte) 26), 0);
                        fs6Var.P = false;
                        ik1Var2.setAnimation(bi9Var2);
                        bi9Var2.I(0);
                        bi9Var2.L(43);
                        ik1Var2.d();
                        return;
                    default:
                        if (fs6Var.T.Z.getTag() == null) {
                            fs6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, zdf.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new yl((byte) 0));
        if (cm.P1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(cm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, zdf.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        e29.w(textView4);
        String M0 = on6.M0(2131743717, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new a51(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new t46(this, photoSize2, photoSize, (byte) 27));
    }

    @Override
    public final boolean c(boolean z) {
        ut6 ut6Var = this.T;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
            String M0 = on6.M0(2131742367, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(on6.M0(2131744365, "Stop"), new zr6(this, (byte) 0));
            alertDialog$Builder.j(on6.M0(2131751730, "Continue"), null);
            ut6Var.showDialog(eeVar);
            return false;
        }
        ut6Var.G1(true, true);
        this.M = false;
        this.L = null;
        return true;
    }

    @Override
    public final void d() {
        this.M = false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return on6.M0(2131742229, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signUp tL_auth_signUp;
        int i;
        if (this.M) {
            return;
        }
        ut6 ut6Var = this.T;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ut6Var.x0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            ut6.M1(this.a, true);
            return;
        }
        this.M = true;
        boolean z = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLRPC.TL_auth_firebasePnvSignUp tL_auth_firebasePnvSignUp = new TLRPC.TL_auth_firebasePnvSignUp();
            tL_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tL_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_firebasePnvSignUp;
        } else {
            TLRPC.TL_auth_signUp tL_auth_signUp2 = new TLRPC.TL_auth_signUp();
            tL_auth_signUp2.phone_code_hash = this.J;
            tL_auth_signUp2.phone_number = this.I;
            tL_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tL_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_signUp2;
        }
        ut6Var.J1(0, true);
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new tc((byte) 0), new k25(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.T.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(cm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            cm.H3(editTextBoldCursor);
        }
        cm.g3(new tq6(this, (byte) 3), ut6.F0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.L = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.T.x0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        ut6 ut6Var = this.T;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ut6Var.x0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            ut6Var.x0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.L;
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
        this.L = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(cm.G).start();
    }

    public final void o(boolean z) {
        ik1 ik1Var = this.n;
        if (ik1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        jk1 jk1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            ik1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ik1Var, property, 1.0f), ObjectAnimator.ofFloat(jk1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new g15(this, (byte) 22));
            this.s.start();
            return;
        }
        ik1Var.setAlpha(1.0f);
        ik1Var.setVisibility(0);
        jk1Var.setAlpha(0.0f);
        jk1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        ut6 ut6Var = this.T;
        if (ut6Var.x0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
        String M0 = on6.M0(2131743718, "TermsOfService");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        if (z) {
            alertDialog$Builder.j(on6.M0(2131754712, "Accept"), new zr6(this, (byte) 1));
            alertDialog$Builder.g(on6.M0(2131751563, "Decline"), new zr6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(on6.M0(2131747437, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ut6Var.x0.text);
        ug7.b(spannableStringBuilder, ut6Var.x0.entities, false, false, false, false, 0);
        eeVar.X = spannableStringBuilder;
        ut6Var.showDialog(eeVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = j6c.A6;
        this.H.setTextColor(j6c.v0(null, i, false));
        int i2 = j6c.x6;
        this.w.setTextColor(j6c.v0(null, i2, false));
        int v0 = j6c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = j6c.f6;
        editTextBoldCursor.setCursorColor(j6c.v0(null, i3, false));
        int v02 = j6c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(j6c.v0(null, i3, false));
        this.x.setTextColor(j6c.v0(null, j6c.k6, false));
        int v03 = j6c.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(j6c.v0(null, j6c.D6, false));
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
