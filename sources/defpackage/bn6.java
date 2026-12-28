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
public final class bn6 extends fva implements nu5 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final pa9 O;
    public final pa9 P;
    public boolean Q;
    public final ou5 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final po6 U;
    public final f38 a;
    public final f38 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final od0 e;
    public final sd0 f;
    public final t91 h;
    public final qj1 n;
    public final rj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public bn6(po6 po6Var, Context context) {
        super(context);
        int i;
        int i2;
        float f;
        this.U = po6Var;
        this.N = false;
        this.Q = true;
        setOrientation(1);
        ou5 ou5Var = new ou5(0, false, false);
        this.R = ou5Var;
        ou5Var.L = true;
        ou5Var.N = false;
        ou5Var.K = false;
        ou5Var.O = false;
        ou5Var.a = po6Var;
        ou5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, nqh.r(78, 78, 1));
        sd0 sd0Var = new sd0((wie) null);
        this.f = sd0Var;
        od0 od0Var = new od0((byte) 7, context, this);
        this.e = od0Var;
        od0Var.setRoundRadius(nm.M(64.0f));
        sd0Var.f(13);
        sd0Var.j(5L, null, null, null);
        od0Var.setImageDrawable(sd0Var);
        frameLayout.addView(od0Var, nqh.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        t91 t91Var = new t91(this, context, paint, (byte) 14);
        this.h = t91Var;
        frameLayout.addView(t91Var, nqh.c(-1.0f, -1));
        t91Var.setOnClickListener(new View.OnClickListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        qj1 qj1Var = bn6Var.n;
                        pa9 pa9Var = bn6Var.O;
                        ou5 ou5Var2 = bn6Var.R;
                        if (bn6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ou5Var2.n(z, new ol6(bn6Var, (byte) 1), new n1(bn6Var, (byte) 26), 0);
                        bn6Var.Q = false;
                        qj1Var.setAnimation(pa9Var);
                        pa9Var.I(0);
                        pa9Var.L(43);
                        qj1Var.d();
                        return;
                    default:
                        if (bn6Var.U.Z.getTag() == null) {
                            bn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        pa9 pa9Var = new pa9(2131623959, nm.M(70.0f), nm.M(70.0f), false, null);
        this.O = pa9Var;
        this.P = new pa9(2131623967, nm.M(70.0f), nm.M(70.0f), false, null);
        qj1 qj1Var = new qj1((byte) 5, context, this);
        this.n = qj1Var;
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        qj1Var.setAnimation(pa9Var);
        qj1Var.setEnabled(false);
        qj1Var.setClickable(false);
        frameLayout.addView(qj1Var, nqh.c(-1.0f, -1));
        qj1Var.addOnAttachStateChangeListener(new an6(this));
        rj1 rj1Var = new rj1(this, context, (byte) 2);
        this.r = rj1Var;
        rj1Var.setSize(nm.M(30.0f));
        rj1Var.setProgressColor(-1);
        frameLayout.addView(rj1Var, nqh.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(ki6.M0(2131745902, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(nm.o());
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, nqh.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(ki6.M0(2131745903, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView2, nqh.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, nqh.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        f38 f38Var = new f38(context, null);
        this.a = f38Var;
        f38Var.setText(ki6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        f38 f38Var2 = bn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        f38Var2.b(f2, f2, true);
                        return;
                    default:
                        f38 f38Var3 = bn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        f38Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        f38Var.e(editTextBoldCursor);
        f38Var.addView(editTextBoldCursor, nqh.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        bn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        bn6Var.h(null);
                        return true;
                }
            }
        });
        f38 f38Var2 = new f38(context, null);
        this.b = f38Var2;
        f38Var2.setText(ki6.M0(2131748671, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(nm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        f38 f38Var22 = bn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        f38Var22.b(f2, f2, true);
                        return;
                    default:
                        f38 f38Var3 = bn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        f38Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        f38Var2.e(editTextBoldCursor2);
        f38Var2.addView(editTextBoldCursor2, nqh.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        bn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        bn6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = nm.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(po6Var.getParentActivity());
            linearLayout.setOrientation(0);
            f38Var.setText(ki6.M0(2131750611, null));
            f38Var2.setText(ki6.M0(2131748670, null));
            linearLayout.addView(f38Var, nqh.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(f38Var2, nqh.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                nm.J3(editTextBoldCursor2);
            }
        } else {
            f38Var.setText(ki6.M0(2131750612, null));
            f38Var2.setText(ki6.M0(2131748671, null));
            frameLayout2.addView(f38Var, nqh.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(f38Var2, nqh.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(ki6.M0(2131752515, "CancelRegistration"));
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        textView3.setPadding(0, nm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView3, nqh.t(-2, -2, i2 | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final bn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                bn6 bn6Var = this.b;
                switch (b) {
                    case 0:
                        qj1 qj1Var2 = bn6Var.n;
                        pa9 pa9Var2 = bn6Var.O;
                        ou5 ou5Var2 = bn6Var.R;
                        if (bn6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ou5Var2.n(z, new ol6(bn6Var, (byte) 1), new n1(bn6Var, (byte) 26), 0);
                        bn6Var.Q = false;
                        qj1Var2.setAnimation(pa9Var2);
                        pa9Var2.I(0);
                        pa9Var2.L(43);
                        qj1Var2.d();
                        return;
                    default:
                        if (bn6Var.U.Z.getTag() == null) {
                            bn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, nqh.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new jm((byte) 0));
        if (nm.Q1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(nm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, nqh.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        wa7.b(textView4);
        String M0 = ki6.M0(2131743646, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new r41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        po6 po6Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
            String M0 = ki6.M0(2131742294, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131754033, "AreYouSureRegistration");
            alertDialog$Builder.g(ki6.M0(2131744294, "Stop"), new um6(this, (byte) 0));
            alertDialog$Builder.j(ki6.M0(2131751694, "Continue"), null);
            po6Var.showDialog(zeVar);
            return false;
        }
        po6Var.O1(true, true);
        this.N = false;
        this.M = null;
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return ki6.M0(2131742156, "YourName");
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
        po6 po6Var = this.U;
        o9d o9dVar = po6Var.y0;
        if (o9dVar != null && o9dVar.popup) {
            q(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            po6.U1(this.a, true);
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
        po6Var.R1(0, true);
        i = ((e) po6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(z, new lc((byte) 0), new iz4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(nm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            nm.J3(editTextBoldCursor);
        }
        nm.i3(new ol6(this, (byte) 3), po6.G0);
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
                this.U.y0 = o9d.a(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        po6 po6Var = this.U;
        o9d o9dVar = po6Var.y0;
        if (o9dVar != null) {
            SerializedData serializedData = new SerializedData(o9dVar.getObjectSize());
            po6Var.y0.serializeToStream(serializedData);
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(nm.G).start();
    }

    public final void o(boolean z) {
        qj1 qj1Var = this.n;
        if (qj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        rj1 rj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            qj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qj1Var, property, 1.0f), ObjectAnimator.ofFloat(rj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new ti4(this, (byte) 25));
            this.s.start();
            return;
        }
        qj1Var.setAlpha(1.0f);
        qj1Var.setVisibility(0);
        rj1Var.setAlpha(0.0f);
        rj1Var.setVisibility(4);
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new oz5(this, photoSize2, photoSize, (byte) 29));
    }

    public final void q(boolean z) {
        po6 po6Var = this.U;
        if (po6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
        String M0 = ki6.M0(2131743647, "TermsOfService");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (z) {
            alertDialog$Builder.j(ki6.M0(2131754712, "Accept"), new um6(this, (byte) 1));
            alertDialog$Builder.g(ki6.M0(2131751527, "Decline"), new um6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(po6Var.y0.text);
        xa7.b(spannableStringBuilder, po6Var.y0.entities, false, false, false, false, 0);
        zeVar.X = spannableStringBuilder;
        po6Var.showDialog(zeVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = aje.A6;
        this.H.setTextColor(aje.v0(null, i, false));
        int i2 = aje.x6;
        this.w.setTextColor(aje.v0(null, i2, false));
        int v0 = aje.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = aje.f6;
        editTextBoldCursor.setCursorColor(aje.v0(null, i3, false));
        int v02 = aje.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(aje.v0(null, i3, false));
        this.x.setTextColor(aje.v0(null, aje.k6, false));
        int v03 = aje.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(aje.v0(null, aje.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
