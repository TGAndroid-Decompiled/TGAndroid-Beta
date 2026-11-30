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
public final class mi6 extends xqa implements bq5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final p59 K;
    public final p59 L;
    public boolean M;
    public final cq5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final ak6 Q;
    public final nx7 a;
    public final nx7 b;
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

    public mi6(ak6 ak6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = ak6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        cq5 cq5Var = new cq5(0, false, false);
        this.N = cq5Var;
        cq5Var.I = true;
        cq5Var.K = false;
        cq5Var.H = false;
        cq5Var.L = false;
        cq5Var.a = ak6Var;
        cq5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, rwe.r(78, 78, 1));
        rb0 rb0Var = new rb0((trb) null);
        this.f = rb0Var;
        mb0 mb0Var = new mb0((byte) 7, context, this);
        this.e = mb0Var;
        mb0Var.setRoundRadius(hl.M(64.0f));
        rb0Var.f(13);
        rb0Var.j(5L, null, null, null);
        mb0Var.setImageDrawable(rb0Var);
        frameLayout.addView(mb0Var, rwe.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81(this, context, paint, (byte) 14);
        this.h = b81Var;
        frameLayout.addView(b81Var, rwe.c(-1.0f, -1));
        b81Var.setOnClickListener(new View.OnClickListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        fi1 fi1Var = mi6Var.n;
                        p59 p59Var = mi6Var.K;
                        cq5 cq5Var2 = mi6Var.N;
                        if (mi6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cq5Var2.n(z, new bh6(mi6Var, (byte) 1), new o1(mi6Var, (byte) 25), 0);
                        mi6Var.M = false;
                        fi1Var.setAnimation(p59Var);
                        p59Var.H(0);
                        p59Var.K(43);
                        fi1Var.d();
                        return;
                    default:
                        if (mi6Var.Q.W.getTag() == null) {
                            mi6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        p59 p59Var = new p59(2131623959, hl.M(70.0f), hl.M(70.0f), false, null);
        this.K = p59Var;
        this.L = new p59(2131623967, hl.M(70.0f), hl.M(70.0f), false, null);
        fi1 fi1Var = new fi1((byte) 4, context, this);
        this.n = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setAnimation(p59Var);
        fi1Var.setEnabled(false);
        fi1Var.setClickable(false);
        frameLayout.addView(fi1Var, rwe.c(-1.0f, -1));
        fi1Var.addOnAttachStateChangeListener(new li6(this));
        gi1 gi1Var = new gi1(this, context, (byte) 2);
        this.r = gi1Var;
        gi1Var.setSize(hl.M(30.0f));
        gi1Var.setProgressColor(-1);
        frameLayout.addView(gi1Var, rwe.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(xd6.M0(2131746057, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(hl.o());
        textView.setLineSpacing(hl.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, rwe.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(xd6.M0(2131746058, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView2, rwe.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, rwe.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        nx7 nx7Var = new nx7(context, null);
        this.a = nx7Var;
        nx7Var.setText(xd6.M0(2131750646, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        nx7 nx7Var2 = mi6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        nx7Var2.b(f2, f2, true);
                        return;
                    default:
                        nx7 nx7Var3 = mi6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        nx7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        nx7Var.e(editTextBoldCursor);
        nx7Var.addView(editTextBoldCursor, rwe.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        mi6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        mi6Var.h(null);
                        return true;
                }
            }
        });
        nx7 nx7Var2 = new nx7(context, null);
        this.b = nx7Var2;
        nx7Var2.setText(xd6.M0(2131748778, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        nx7 nx7Var22 = mi6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        nx7Var22.b(f2, f2, true);
                        return;
                    default:
                        nx7 nx7Var3 = mi6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        nx7Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        nx7Var2.e(editTextBoldCursor2);
        nx7Var2.addView(editTextBoldCursor2, rwe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        mi6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        mi6Var.h(null);
                        return true;
                }
            }
        });
        boolean N1 = hl.N1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (N1) {
            LinearLayout linearLayout = new LinearLayout(ak6Var.getParentActivity());
            linearLayout.setOrientation(0);
            nx7Var.setText(xd6.M0(2131750645, null));
            nx7Var2.setText(xd6.M0(2131748777, null));
            linearLayout.addView(nx7Var, rwe.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(nx7Var2, rwe.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                hl.F3(editTextBoldCursor2);
            }
        } else {
            nx7Var.setText(xd6.M0(2131750646, null));
            nx7Var2.setText(xd6.M0(2131748778, null));
            frameLayout2.addView(nx7Var, rwe.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(nx7Var2, rwe.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(xd6.M0(2131752545, "CancelRegistration"));
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(hl.M(2.0f), 1.0f);
        textView3.setPadding(0, hl.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, rwe.t(-2, -2, (xd6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final mi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                mi6 mi6Var = this.b;
                switch (b) {
                    case 0:
                        fi1 fi1Var2 = mi6Var.n;
                        p59 p59Var2 = mi6Var.K;
                        cq5 cq5Var2 = mi6Var.N;
                        if (mi6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cq5Var2.n(z, new bh6(mi6Var, (byte) 1), new o1(mi6Var, (byte) 25), 0);
                        mi6Var.M = false;
                        fi1Var2.setAnimation(p59Var2);
                        p59Var2.H(0);
                        p59Var2.K(43);
                        fi1Var2.d();
                        return;
                    default:
                        if (mi6Var.Q.W.getTag() == null) {
                            mi6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, rwe.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new dl((byte) 0));
        if (hl.N1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(hl.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, rwe.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        er9.c(textView4);
        String M0 = xd6.M0(2131743842, "TermsOfServiceLogin");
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
        hl.d3(new ou5(this, photoSize2, photoSize, (byte) 25));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        ak6 ak6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
            String M0 = xd6.M0(2131742498, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(xd6.M0(2131744490, "Stop"), new gi6(this, (byte) 0));
            alertDialog$Builder.j(xd6.M0(2131751728, "Continue"), null);
            ak6Var.showDialog(idVar);
            return false;
        }
        ak6Var.x1(true, true);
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
    public ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return xd6.M0(2131742360, "YourName");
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
        ak6 ak6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ak6Var.s0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            ak6.D1(this.a, true);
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
        ak6Var.A1(0, true);
        i = ((e) ak6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new ic((byte) 0), new iv4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(hl.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            hl.F3(editTextBoldCursor);
        }
        hl.e3(new bh6(this, (byte) 3), ak6.A0);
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
            ed4.g(e, true);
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
        ak6 ak6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = ak6Var.s0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            ak6Var.s0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(hl.G).start();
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
            this.s.addListener(new cf5(this, (byte) 13));
            this.s.start();
            return;
        }
        fi1Var.setAlpha(1.0f);
        fi1Var.setVisibility(0);
        gi1Var.setAlpha(0.0f);
        gi1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        ak6 ak6Var = this.Q;
        if (ak6Var.s0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
        String M0 = xd6.M0(2131743843, "TermsOfService");
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        if (z) {
            alertDialog$Builder.j(xd6.M0(2131754712, "Accept"), new gi6(this, (byte) 1));
            alertDialog$Builder.g(xd6.M0(2131751561, "Decline"), new gi6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(xd6.M0(2131747550, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ak6Var.s0.text);
        a77.b(spannableStringBuilder, ak6Var.s0.entities, false, false, false, false, 0);
        idVar.U = spannableStringBuilder;
        ak6Var.showDialog(idVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = xrb.G6;
        this.E.setTextColor(xrb.w0(null, i, false));
        int i2 = xrb.D6;
        this.w.setTextColor(xrb.w0(null, i2, false));
        int w0 = xrb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(w0);
        int i3 = xrb.l6;
        editTextBoldCursor.setCursorColor(xrb.w0(null, i3, false));
        int w02 = xrb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(w02);
        editTextBoldCursor2.setCursorColor(xrb.w0(null, i3, false));
        this.x.setTextColor(xrb.w0(null, xrb.q6, false));
        int w03 = xrb.w0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(w03);
        textView.setLinkTextColor(xrb.w0(null, xrb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void G(float f) {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}
