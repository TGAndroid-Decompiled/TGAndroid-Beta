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
public final class uk6 extends qua implements hs5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final d99 K;
    public final d99 L;
    public boolean M;
    public final is5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final im6 Q;
    public final x08 a;
    public final x08 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final pc0 e;
    public final uc0 f;
    public final e91 h;
    public final kj1 n;
    public final lj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public uk6(im6 im6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = im6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        is5 is5Var = new is5(0, false, false);
        this.N = is5Var;
        is5Var.I = true;
        is5Var.K = false;
        is5Var.H = false;
        is5Var.L = false;
        is5Var.a = im6Var;
        is5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, n0f.r(78, 78, 1));
        uc0 uc0Var = new uc0((nvb) null);
        this.f = uc0Var;
        pc0 pc0Var = new pc0((byte) 7, context, this);
        this.e = pc0Var;
        pc0Var.setRoundRadius(ul.M(64.0f));
        uc0Var.f(13);
        uc0Var.j(5L, null, null, null);
        pc0Var.setImageDrawable(uc0Var);
        frameLayout.addView(pc0Var, n0f.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        e91 e91Var = new e91(this, context, paint, (byte) 14);
        this.h = e91Var;
        frameLayout.addView(e91Var, n0f.c(-1.0f, -1));
        e91Var.setOnClickListener(new View.OnClickListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        kj1 kj1Var = uk6Var.n;
                        d99 d99Var = uk6Var.K;
                        is5 is5Var2 = uk6Var.N;
                        if (uk6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        is5Var2.n(z, new jj6(uk6Var, (byte) 1), new o1(uk6Var, (byte) 26), 0);
                        uk6Var.M = false;
                        kj1Var.setAnimation(d99Var);
                        d99Var.I(0);
                        d99Var.L(43);
                        kj1Var.d();
                        return;
                    default:
                        if (uk6Var.Q.W.getTag() == null) {
                            uk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        d99 d99Var = new d99(2131623959, ul.M(70.0f), ul.M(70.0f), false, null);
        this.K = d99Var;
        this.L = new d99(2131623967, ul.M(70.0f), ul.M(70.0f), false, null);
        kj1 kj1Var = new kj1((byte) 4, context, this);
        this.n = kj1Var;
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        kj1Var.setAnimation(d99Var);
        kj1Var.setEnabled(false);
        kj1Var.setClickable(false);
        frameLayout.addView(kj1Var, n0f.c(-1.0f, -1));
        kj1Var.addOnAttachStateChangeListener(new tk6(this));
        lj1 lj1Var = new lj1(this, context, (byte) 2);
        this.r = lj1Var;
        lj1Var.setSize(ul.M(30.0f));
        lj1Var.setProgressColor(-1);
        frameLayout.addView(lj1Var, n0f.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(fg6.M0(2131746013, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ul.o());
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, n0f.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(fg6.M0(2131746014, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, n0f.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        x08 x08Var = new x08(context, null);
        this.a = x08Var;
        x08Var.setText(fg6.M0(2131750647, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        x08 x08Var2 = uk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        x08Var2.b(f2, f2, true);
                        return;
                    default:
                        x08 x08Var3 = uk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        x08Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        x08Var.e(editTextBoldCursor);
        x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        uk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        uk6Var.h(null);
                        return true;
                }
            }
        });
        x08 x08Var2 = new x08(context, null);
        this.b = x08Var2;
        x08Var2.setText(fg6.M0(2131748776, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ul.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        x08 x08Var22 = uk6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        x08Var22.b(f2, f2, true);
                        return;
                    default:
                        x08 x08Var3 = uk6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        x08Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        x08Var2.e(editTextBoldCursor2);
        x08Var2.addView(editTextBoldCursor2, n0f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        uk6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        uk6Var.h(null);
                        return true;
                }
            }
        });
        boolean O1 = ul.O1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (O1) {
            LinearLayout linearLayout = new LinearLayout(im6Var.getParentActivity());
            linearLayout.setOrientation(0);
            x08Var.setText(fg6.M0(2131750646, null));
            x08Var2.setText(fg6.M0(2131748775, null));
            linearLayout.addView(x08Var, n0f.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(x08Var2, n0f.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                ul.G3(editTextBoldCursor2);
            }
        } else {
            x08Var.setText(fg6.M0(2131750647, null));
            x08Var2.setText(fg6.M0(2131748776, null));
            frameLayout2.addView(x08Var, n0f.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(x08Var2, n0f.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(fg6.M0(2131752546, "CancelRegistration"));
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(ul.M(2.0f), 1.0f);
        textView3.setPadding(0, ul.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, n0f.t(-2, -2, (fg6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final uk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                uk6 uk6Var = this.b;
                switch (b) {
                    case 0:
                        kj1 kj1Var2 = uk6Var.n;
                        d99 d99Var2 = uk6Var.K;
                        is5 is5Var2 = uk6Var.N;
                        if (uk6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        is5Var2.n(z, new jj6(uk6Var, (byte) 1), new o1(uk6Var, (byte) 26), 0);
                        uk6Var.M = false;
                        kj1Var2.setAnimation(d99Var2);
                        d99Var2.I(0);
                        d99Var2.L(43);
                        kj1Var2.d();
                        return;
                    default:
                        if (uk6Var.Q.W.getTag() == null) {
                            uk6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, n0f.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new ql((byte) 0));
        if (ul.O1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(ul.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, n0f.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        ou9.e(textView4);
        String M0 = fg6.M0(2131743792, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new e41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new dx5(this, photoSize2, photoSize, (byte) 25));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        im6 im6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
            String M0 = fg6.M0(2131742448, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(fg6.M0(2131744440, "Stop"), new ok6(this, (byte) 0));
            alertDialog$Builder.j(fg6.M0(2131751729, "Continue"), null);
            im6Var.showDialog(wdVar);
            return false;
        }
        im6Var.y1(true, true);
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
    public xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return fg6.M0(2131742310, "YourName");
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
        im6 im6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = im6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            im6.E1(this.a, true);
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
        im6Var.B1(0, true);
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new sc((byte) 0), new ox4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(ul.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            ul.G3(editTextBoldCursor);
        }
        ul.f3(new jj6(this, (byte) 3), im6.A0);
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
            if4.g(e, true);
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
        im6 im6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = im6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            im6Var.s0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(ul.G).start();
    }

    public final void o(boolean z) {
        kj1 kj1Var = this.n;
        if (kj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        lj1 lj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            kj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kj1Var, property, 1.0f), ObjectAnimator.ofFloat(lj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new xw4(this, (byte) 19));
            this.s.start();
            return;
        }
        kj1Var.setAlpha(1.0f);
        kj1Var.setVisibility(0);
        lj1Var.setAlpha(0.0f);
        lj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        im6 im6Var = this.Q;
        if (im6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
        String M0 = fg6.M0(2131743793, "TermsOfService");
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(fg6.M0(2131754712, "Accept"), new ok6(this, (byte) 1));
            alertDialog$Builder.g(fg6.M0(2131751562, "Decline"), new ok6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(fg6.M0(2131747506, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(im6Var.s0.text);
        k97.b(spannableStringBuilder, im6Var.s0.entities, false, false, false, false, 0);
        wdVar.U = spannableStringBuilder;
        im6Var.showDialog(wdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = svb.G6;
        this.E.setTextColor(svb.x0(null, i, false));
        int i2 = svb.D6;
        this.w.setTextColor(svb.x0(null, i2, false));
        int x0 = svb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(x0);
        int i3 = svb.l6;
        editTextBoldCursor.setCursorColor(svb.x0(null, i3, false));
        int x02 = svb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(x02);
        editTextBoldCursor2.setCursorColor(svb.x0(null, i3, false));
        this.x.setTextColor(svb.x0(null, svb.q6, false));
        int x03 = svb.x0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(x03);
        textView.setLinkTextColor(svb.x0(null, svb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
