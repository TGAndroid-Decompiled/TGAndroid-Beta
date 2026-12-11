package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Timer;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i88 extends hva implements nu7, bwb {
    public int E;
    public int F;
    public double G;
    public double H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public final int M;
    public int N;
    public String O;
    public int P;
    public int Q;
    public final m88 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final zb n;
    public final zb r;
    public final j88 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public i88(m88 m88Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.R = m88Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = jwb.D6;
        hxb.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = jwb.G6;
        ah4.w(textView2, i10, null, 1, 18.0f);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (jh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (jh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, b1f.r(-2, -2, i6));
            ImageView k = ah4.k(context, 2131232544);
            boolean z = jh6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, b1f.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (jh6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, b1f.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, b1f.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, b1f.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, b1f.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = ah4.k(context, 2131232774);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hxb.s(k2, i10, null, mode);
                frameLayout2.addView(k2, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232772);
                hxb.s(imageView, jwb.P9, null, mode);
                frameLayout2.addView(imageView, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(jh6.M0(2131745222, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232773);
                hxb.s(imageView2, jwb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, b1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(jh6.M0(2131745216, null));
            }
            addView(textView2, b1f.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, b1f.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        zb zbVar = new zb(context, (byte) 27);
        this.n = zbVar;
        hxb.X(zbVar, i9, null);
        zbVar.setLineSpacing(am.M(f), 1.0f);
        if (i == 3) {
            zbVar.setTextSize(1, 14.0f);
            if (jh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(zbVar, b1f.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(jwb.x0(null, jwb.Vi, false));
            paint2.setColor(jwb.x0(null, jwb.Wi, false));
            this.s = view;
            if (jh6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            zbVar.setGravity(i4);
            addView((View) view, b1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            zbVar.setPadding(0, am.M(f), 0, am.M(10.0f));
            zbVar.setTextSize(1, 15.0f);
            zbVar.setGravity(49);
            addView(zbVar, b1f.r(-2, -2, 49));
        }
        zb zbVar2 = new zb(context, (byte) 28);
        this.r = zbVar2;
        hxb.X(zbVar2, jwb.q6, null);
        zbVar2.setLineSpacing(am.M(f), 1.0f);
        zbVar2.setPadding(0, am.M(f), 0, am.M(10.0f));
        zbVar2.setTextSize(1, 15.0f);
        zbVar2.setGravity(49);
        if (i == 1) {
            zbVar2.setText(jh6.M0(2131751402, null));
        } else {
            zbVar2.setText(jh6.M0(2131751408, null));
        }
        addView(zbVar2, b1f.r(-2, -2, 49));
        zbVar2.setOnClickListener(new fb7(this, (byte) 11));
    }

    public String getCode() {
        if (this.d == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            if (i < editTextBoldCursorArr.length) {
                sb.append(qe8.i(editTextBoldCursorArr[i].getText().toString(), false));
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        m88 m88Var = this.R;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744399, null);
            alertDialog$Builder.j(jh6.M0(2131751730, null), null);
            alertDialog$Builder.g(jh6.M0(2131744417, null), new e88(this, (byte) 0));
            m88Var.showDialog(ceVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        ConnectionsManager.getInstance(m88.l0(m88Var)).sendRequest(tL_auth_cancelCode, new vg2((byte) 0), 2);
        r();
        q();
        int i = this.M;
        if (i == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        return true;
    }

    @Override
    public final void d() {
        this.K = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.J && (editTextBoldCursorArr = this.d) != null) {
            if (i == ru7.l4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == ru7.m4) {
                String valueOf = String.valueOf(objArr[0]);
                if (am.x(this.O, valueOf)) {
                    this.I = true;
                    this.d[0].setText(valueOf);
                    this.I = false;
                    h(null);
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = this.M;
        if (i == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        r();
        q();
    }

    @Override
    public final void h(String str) {
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            am.C3(this.c);
            return;
        }
        this.K = true;
        int i = this.M;
        if (i == 2) {
            am.B3(false);
            ru7.e().n(this, ru7.l4);
        } else if (i == 3) {
            am.A3(false);
            ru7.e().n(this, ru7.m4);
        }
        this.J = false;
        m88 m88Var = this.R;
        m88Var.R1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        m88Var.C1();
        ConnectionsManager.getInstance(m88.k0(m88Var)).sendRequest(verifyphone, new dr7(this, verifyphone, (byte) 3), 2);
    }

    @Override
    public final void j() {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            for (int length = this.d.length - 1; length >= 0; length--) {
                if (length == 0 || this.d[length].length() != 0) {
                    this.d[length].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = this.d[length];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    am.H3(this.d[length]);
                    return;
                }
            }
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (bundle != null) {
            this.J = true;
            int i9 = this.M;
            if (i9 == 2) {
                am.B3(true);
                ru7.e().a(this, ru7.l4);
            } else if (i9 == 3) {
                am.A3(true);
                ru7.e().a(this, ru7.m4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i10 = bundle.getInt("timeout");
            this.E = i10;
            this.Q = i10;
            this.N = bundle.getInt("nextType");
            this.O = bundle.getString("pattern");
            int i11 = bundle.getInt("length");
            this.P = i11;
            if (i11 == 0) {
                i11 = 5;
                this.P = 5;
            }
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            CharSequence charSequence = "";
            if (editTextBoldCursorArr != null && editTextBoldCursorArr.length == i11) {
                int i12 = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.d;
                    if (i12 >= editTextBoldCursorArr2.length) {
                        break;
                    }
                    editTextBoldCursorArr2[i12].setText("");
                    i12++;
                }
            } else {
                this.d = new EditTextBoldCursor[i11];
                for (final int i13 = 0; i13 < this.P; i13++) {
                    this.d[i13] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i13];
                    int i14 = jwb.G6;
                    hxb.X(editTextBoldCursor, i14, null);
                    hxb.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(am.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232710).mutate();
                    hxb.x(this, mutate, jwb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(am.o());
                    this.d[i13].setPadding(0, 0, 0, 0);
                    this.d[i13].setGravity(49);
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.d;
                    if (i9 == 3) {
                        editTextBoldCursorArr3[i13].setEnabled(false);
                        this.d[i13].setInputType(0);
                        this.d[i13].setVisibility(8);
                    } else {
                        editTextBoldCursorArr3[i13].setInputType(3);
                    }
                    EditTextBoldCursor editTextBoldCursor2 = this.d[i13];
                    if (i13 != this.P - 1) {
                        i = 7;
                    } else {
                        i = 0;
                    }
                    this.c.addView(editTextBoldCursor2, b1f.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new g88(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                i88 i88Var = i88.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = i88Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = i88Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    i88Var.d[i17].requestFocus();
                                    i88Var.d[i17].dispatchKeyEvent(keyEvent);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                    this.d[i13].setOnEditorActionListener(new t6(this, (byte) 19));
                }
            }
            j88 j88Var = this.s;
            if (j88Var != null) {
                if (this.N != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                j88Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String k = gwb.k(new StringBuilder("+"), this.a, qe8.g());
            if (i9 == 2) {
                charSequence = am.V2(jh6.a0("SentSmsCode", null, 2131745217, jh6.a(k)));
            } else if (i9 == 3) {
                charSequence = am.V2(jh6.a0("SentCallCode", null, 2131745220, jh6.a(k)));
            } else if (i9 == 4) {
                charSequence = am.V2(jh6.a0("SentCallOnly", null, 2131745219, jh6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                am.H3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                am.w1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            zb zbVar = this.r;
            zb zbVar2 = this.n;
            if (i9 == 3) {
                int i15 = this.N;
                i2 = 2;
                if (i15 == 4 || i15 == 2) {
                    zbVar.setVisibility(8);
                    zbVar2.setVisibility(0);
                    int i16 = this.N;
                    if (i16 == 4) {
                        zbVar2.setText(jh6.a0("CallText", null, 2131752576, 1, 0));
                    } else if (i16 == 2) {
                        zbVar2.setText(jh6.a0("SmsText", null, 2131744945, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i2 = 2;
            }
            if (i9 == i2) {
                int i17 = this.N;
                i3 = 0;
                if (i17 == 4 || i17 == 3) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    zbVar2.setText(jh6.a0("CallText", null, 2131752576, objArr));
                    if (this.E < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    zbVar.setVisibility(i6);
                    if (this.E < 1000) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    zbVar2.setVisibility(i7);
                    p();
                    return;
                }
            } else {
                i3 = 0;
            }
            if (i9 == 4 && this.N == 2) {
                Object[] objArr2 = new Object[2];
                objArr2[i3] = 2;
                objArr2[1] = 0;
                zbVar2.setText(jh6.a0("SmsText", null, 2131744945, objArr2));
                if (this.E < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                zbVar.setVisibility(i4);
                if (this.E < 1000) {
                    i5 = 8;
                } else {
                    i5 = i3;
                }
                zbVar2.setVisibility(i5);
                p();
                return;
            }
            zbVar2.setVisibility(8);
            zbVar.setVisibility(8);
            o();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.F = 15000;
        this.x = new Timer();
        this.H = System.currentTimeMillis();
        this.x.schedule(new gz3(this, (byte) 2), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M != 3 && this.h != null) {
            int bottom = this.e.getBottom();
            int measuredHeight = getMeasuredHeight() - bottom;
            zb zbVar = this.r;
            if (zbVar.getVisibility() == 0) {
                int measuredHeight2 = zbVar.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight2;
                zbVar.layout(zbVar.getLeft(), i5, zbVar.getRight(), measuredHeight2 + i5);
            } else {
                zb zbVar2 = this.n;
                if (zbVar2.getVisibility() == 0) {
                    int measuredHeight3 = zbVar2.getMeasuredHeight();
                    i5 = (measuredHeight + bottom) - measuredHeight3;
                    zbVar2.layout(zbVar2.getLeft(), i5, zbVar2.getRight(), measuredHeight3 + i5);
                } else {
                    i5 = measuredHeight + bottom;
                }
            }
            LinearLayout linearLayout = this.c;
            int measuredHeight4 = linearLayout.getMeasuredHeight();
            int g = zr8.g(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M != 3 && (imageView = this.h) != null) {
            int M = am.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = am.M(80.0f);
            int M3 = am.M(291.0f);
            m88 m88Var = this.R;
            if (m88Var.t0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(m88Var.t0, M3));
            }
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new h88(this), 0L, 1000L);
    }

    public final void q() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void s() {
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        m88 m88Var = this.R;
        m88Var.C1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        ConnectionsManager.getInstance(m88.i0(m88Var)).sendRequest(tL_auth_resendCode, new zb5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d != null) {
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.d;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            editTextBoldCursor.setCursorColor(jwb.x0(null, jwb.G6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
