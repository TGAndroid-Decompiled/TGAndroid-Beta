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
public final class hh6 extends ppa implements xo5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final j49 K;
    public final j49 L;
    public boolean M;
    public final yo5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final vi6 Q;
    public final hw7 a;
    public final hw7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final mb0 e;
    public final rb0 f;
    public final b81 h;
    public final fi1 n;
    public final gi1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public hh6(vi6 vi6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = vi6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        yo5 yo5Var = new yo5(0, false, false);
        this.N = yo5Var;
        yo5Var.I = true;
        yo5Var.K = false;
        yo5Var.H = false;
        yo5Var.L = false;
        yo5Var.a = vi6Var;
        yo5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, que.r(78, 78, 1));
        rb0 rb0Var = new rb0((kqb) null);
        this.f = rb0Var;
        mb0 mb0Var = new mb0((byte) 7, context, this);
        this.e = mb0Var;
        mb0Var.setRoundRadius(gl.M(64.0f));
        rb0Var.f(13);
        rb0Var.j(5L, null, null, null);
        mb0Var.setImageDrawable(rb0Var);
        frameLayout.addView(mb0Var, que.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81(this, context, paint, (byte) 14);
        this.h = b81Var;
        frameLayout.addView(b81Var, que.c(-1.0f, -1));
        b81Var.setOnClickListener(new View.OnClickListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        fi1 fi1Var = hh6Var.n;
                        j49 j49Var = hh6Var.K;
                        yo5 yo5Var2 = hh6Var.N;
                        if (hh6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yo5Var2.n(z, new wf6(hh6Var, (byte) 1), new o1(hh6Var, (byte) 25), 0);
                        hh6Var.M = false;
                        fi1Var.setAnimation(j49Var);
                        j49Var.H(0);
                        j49Var.K(43);
                        fi1Var.d();
                        return;
                    default:
                        if (hh6Var.Q.W.getTag() == null) {
                            hh6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        j49 j49Var = new j49(2131623959, gl.M(70.0f), gl.M(70.0f), false, null);
        this.K = j49Var;
        this.L = new j49(2131623967, gl.M(70.0f), gl.M(70.0f), false, null);
        fi1 fi1Var = new fi1((byte) 4, context, this);
        this.n = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setAnimation(j49Var);
        fi1Var.setEnabled(false);
        fi1Var.setClickable(false);
        frameLayout.addView(fi1Var, que.c(-1.0f, -1));
        fi1Var.addOnAttachStateChangeListener(new gh6(this));
        gi1 gi1Var = new gi1(this, context, (byte) 2);
        this.r = gi1Var;
        gi1Var.setSize(gl.M(30.0f));
        gi1Var.setProgressColor(-1);
        frameLayout.addView(gi1Var, que.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(sc6.M0(2131746057, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, que.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(sc6.M0(2131746058, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, que.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, que.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        hw7 hw7Var = new hw7(context, null);
        this.a = hw7Var;
        hw7Var.setText(sc6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        hw7 hw7Var2 = hh6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        hw7Var2.b(f2, f2, true);
                        return;
                    default:
                        hw7 hw7Var3 = hh6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        hw7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        hw7Var.e(editTextBoldCursor);
        hw7Var.addView(editTextBoldCursor, que.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        hh6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        hh6Var.h(null);
                        return true;
                }
            }
        });
        hw7 hw7Var2 = new hw7(context, null);
        this.b = hw7Var2;
        hw7Var2.setText(sc6.M0(2131748778, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(gl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        hw7 hw7Var22 = hh6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        hw7Var22.b(f2, f2, true);
                        return;
                    default:
                        hw7 hw7Var3 = hh6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        hw7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        hw7Var2.e(editTextBoldCursor2);
        hw7Var2.addView(editTextBoldCursor2, que.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        hh6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        hh6Var.h(null);
                        return true;
                }
            }
        });
        boolean N1 = gl.N1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (N1) {
            LinearLayout linearLayout = new LinearLayout(vi6Var.getParentActivity());
            linearLayout.setOrientation(0);
            hw7Var.setText(sc6.M0(2131750645, null));
            hw7Var2.setText(sc6.M0(2131748777, null));
            linearLayout.addView(hw7Var, que.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(hw7Var2, que.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                gl.F3(editTextBoldCursor2);
            }
        } else {
            hw7Var.setText(sc6.M0(2131750646, null));
            hw7Var2.setText(sc6.M0(2131748778, null));
            frameLayout2.addView(hw7Var, que.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(hw7Var2, que.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(sc6.M0(2131752545, "CancelRegistration"));
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(gl.M(2.0f), 1.0f);
        textView3.setPadding(0, gl.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, que.t(-2, -2, (sc6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final hh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                hh6 hh6Var = this.b;
                switch (b) {
                    case 0:
                        fi1 fi1Var2 = hh6Var.n;
                        j49 j49Var2 = hh6Var.K;
                        yo5 yo5Var2 = hh6Var.N;
                        if (hh6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yo5Var2.n(z, new wf6(hh6Var, (byte) 1), new o1(hh6Var, (byte) 25), 0);
                        hh6Var.M = false;
                        fi1Var2.setAnimation(j49Var2);
                        j49Var2.H(0);
                        j49Var2.K(43);
                        fi1Var2.d();
                        return;
                    default:
                        if (hh6Var.Q.W.getTag() == null) {
                            hh6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, que.r(-1, -1, 83));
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
        frameLayout3.addView(textView4, que.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        uq9.c(textView4);
        String M0 = sc6.M0(2131743842, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new b31(this, (byte) 8), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new lt5(this, photoSize2, photoSize, (byte) 25));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        vi6 vi6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
            String M0 = sc6.M0(2131742571, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(sc6.M0(2131744490, "Stop"), new bh6(this, (byte) 0));
            alertDialog$Builder.j(sc6.M0(2131751728, "Continue"), null);
            vi6Var.showDialog(hdVar);
            return false;
        }
        vi6Var.x1(true, true);
        this.J = false;
        this.I = null;
        return true;
    }

    @Override
    public final void d() {
        this.J = false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return sc6.M0(2131742433, "YourName");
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
        vi6 vi6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = vi6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            vi6.D1(this.a, true);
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
        vi6Var.A1(0, true);
        i = ((e) vi6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new hc((byte) 0), new vu4(this, (byte) 15), 10);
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
        gl.e3(new wf6(this, (byte) 3), vi6.A0);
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
            yc4.g(e, true);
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
        vi6 vi6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = vi6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            vi6Var.s0.serializeToStream(serializedData);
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
        fi1 fi1Var = this.n;
        if (fi1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        gi1 gi1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            fi1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var, property, 1.0f), ObjectAnimator.ofFloat(gi1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new yd5(this, (byte) 13));
            this.s.start();
            return;
        }
        fi1Var.setAlpha(1.0f);
        fi1Var.setVisibility(0);
        gi1Var.setAlpha(0.0f);
        gi1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        vi6 vi6Var = this.Q;
        if (vi6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
        String M0 = sc6.M0(2131743843, "TermsOfService");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (z) {
            alertDialog$Builder.j(sc6.M0(2131754712, "Accept"), new bh6(this, (byte) 1));
            alertDialog$Builder.g(sc6.M0(2131751561, "Decline"), new bh6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vi6Var.s0.text);
        y57.b(spannableStringBuilder, vi6Var.s0.entities, false, false, false, false, 0);
        hdVar.U = spannableStringBuilder;
        vi6Var.showDialog(hdVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = pqb.G6;
        this.E.setTextColor(pqb.w0(null, i, false));
        int i2 = pqb.D6;
        this.w.setTextColor(pqb.w0(null, i2, false));
        int w0 = pqb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = pqb.l6;
        editTextBoldCursor.setCursorColor(pqb.w0(null, i3, false));
        int w02 = pqb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(pqb.w0(null, i3, false));
        this.x.setTextColor(pqb.w0(null, pqb.q6, false));
        int w03 = pqb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(pqb.w0(null, pqb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void G(float f) {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}
