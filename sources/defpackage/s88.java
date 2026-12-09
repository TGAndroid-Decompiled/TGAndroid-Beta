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
public final class s88 extends nva implements zu7, fwb {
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
    public final w88 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ac n;
    public final ac r;
    public final t88 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public s88(w88 w88Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.R = w88Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = nwb.D6;
        lxb.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = nwb.G6;
        bh4.w(textView2, i10, null, 1, 18.0f);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (kh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (kh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, k1f.r(-2, -2, i6));
            ImageView k = bh4.k(context, 2131232544);
            boolean z = kh6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, k1f.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (kh6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, k1f.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, k1f.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, k1f.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, k1f.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = bh4.k(context, 2131232774);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                lxb.s(k2, i10, null, mode);
                frameLayout2.addView(k2, k1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232772);
                lxb.s(imageView, nwb.P9, null, mode);
                frameLayout2.addView(imageView, k1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(kh6.M0(2131745236, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232773);
                lxb.s(imageView2, nwb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, k1f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(kh6.M0(2131745230, null));
            }
            addView(textView2, k1f.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, k1f.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        ac acVar = new ac(context, (byte) 27);
        this.n = acVar;
        lxb.X(acVar, i9, null);
        acVar.setLineSpacing(bm.M(f), 1.0f);
        if (i == 3) {
            acVar.setTextSize(1, 14.0f);
            if (kh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(acVar, k1f.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(nwb.x0(null, nwb.Vi, false));
            paint2.setColor(nwb.x0(null, nwb.Wi, false));
            this.s = view;
            if (kh6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            acVar.setGravity(i4);
            addView((View) view, k1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            acVar.setPadding(0, bm.M(f), 0, bm.M(10.0f));
            acVar.setTextSize(1, 15.0f);
            acVar.setGravity(49);
            addView(acVar, k1f.r(-2, -2, 49));
        }
        ac acVar2 = new ac(context, (byte) 28);
        this.r = acVar2;
        lxb.X(acVar2, nwb.q6, null);
        acVar2.setLineSpacing(bm.M(f), 1.0f);
        acVar2.setPadding(0, bm.M(f), 0, bm.M(10.0f));
        acVar2.setTextSize(1, 15.0f);
        acVar2.setGravity(49);
        if (i == 1) {
            acVar2.setText(kh6.M0(2131751401, null));
        } else {
            acVar2.setText(kh6.M0(2131751407, null));
        }
        addView(acVar2, k1f.r(-2, -2, 49));
        acVar2.setOnClickListener(new sc7(this, (byte) 10));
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
                sb.append(ze8.i(editTextBoldCursorArr[i].getText().toString(), false));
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
        w88 w88Var = this.R;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
            String M0 = kh6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131744413, null);
            alertDialog$Builder.j(kh6.M0(2131751729, null), null);
            alertDialog$Builder.g(kh6.M0(2131744431, null), new o88(this, (byte) 0));
            w88Var.showDialog(deVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        ConnectionsManager.getInstance(w88.k0(w88Var)).sendRequest(tL_auth_cancelCode, new wg2((byte) 0), 2);
        r();
        q();
        int i = this.M;
        if (i == 2) {
            bm.B3(false);
            dv7.e().n(this, dv7.l4);
        } else if (i == 3) {
            bm.A3(false);
            dv7.e().n(this, dv7.m4);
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
            if (i == dv7.l4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == dv7.m4) {
                String valueOf = String.valueOf(objArr[0]);
                if (bm.x(this.O, valueOf)) {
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
            bm.B3(false);
            dv7.e().n(this, dv7.l4);
        } else if (i == 3) {
            bm.A3(false);
            dv7.e().n(this, dv7.m4);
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
            bm.C3(this.c);
            return;
        }
        this.K = true;
        int i = this.M;
        if (i == 2) {
            bm.B3(false);
            dv7.e().n(this, dv7.l4);
        } else if (i == 3) {
            bm.A3(false);
            dv7.e().n(this, dv7.m4);
        }
        this.J = false;
        w88 w88Var = this.R;
        w88Var.Q1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        w88Var.B1();
        ConnectionsManager.getInstance(w88.j0(w88Var)).sendRequest(verifyphone, new qr7(this, verifyphone, (byte) 3), 2);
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
                    bm.H3(this.d[length]);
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
                bm.B3(true);
                dv7.e().a(this, dv7.l4);
            } else if (i9 == 3) {
                bm.A3(true);
                dv7.e().a(this, dv7.m4);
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
                    int i14 = nwb.G6;
                    lxb.X(editTextBoldCursor, i14, null);
                    lxb.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(bm.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232710).mutate();
                    lxb.x(this, mutate, nwb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(bm.o());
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
                    this.c.addView(editTextBoldCursor2, k1f.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new q88(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                s88 s88Var = s88.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = s88Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = s88Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    s88Var.d[i17].requestFocus();
                                    s88Var.d[i17].dispatchKeyEvent(keyEvent);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                    this.d[i13].setOnEditorActionListener(new t6(this, (byte) 18));
                }
            }
            t88 t88Var = this.s;
            if (t88Var != null) {
                if (this.N != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                t88Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String k = kwb.k(new StringBuilder("+"), this.a, ze8.g());
            if (i9 == 2) {
                charSequence = bm.V2(kh6.a0("SentSmsCode", null, 2131745231, kh6.a(k)));
            } else if (i9 == 3) {
                charSequence = bm.V2(kh6.a0("SentCallCode", null, 2131745234, kh6.a(k)));
            } else if (i9 == 4) {
                charSequence = bm.V2(kh6.a0("SentCallOnly", null, 2131745233, kh6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                bm.H3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                bm.w1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            ac acVar = this.r;
            ac acVar2 = this.n;
            if (i9 == 3) {
                int i15 = this.N;
                i2 = 2;
                if (i15 == 4 || i15 == 2) {
                    acVar.setVisibility(8);
                    acVar2.setVisibility(0);
                    int i16 = this.N;
                    if (i16 == 4) {
                        acVar2.setText(kh6.a0("CallText", null, 2131752575, 1, 0));
                    } else if (i16 == 2) {
                        acVar2.setText(kh6.a0("SmsText", null, 2131744959, 1, 0));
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
                    acVar2.setText(kh6.a0("CallText", null, 2131752575, objArr));
                    if (this.E < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    acVar.setVisibility(i6);
                    if (this.E < 1000) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    acVar2.setVisibility(i7);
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
                acVar2.setText(kh6.a0("SmsText", null, 2131744959, objArr2));
                if (this.E < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                acVar.setVisibility(i4);
                if (this.E < 1000) {
                    i5 = 8;
                } else {
                    i5 = i3;
                }
                acVar2.setVisibility(i5);
                p();
                return;
            }
            acVar2.setVisibility(8);
            acVar.setVisibility(8);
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
        this.x.schedule(new iz3(this, (byte) 2), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M != 3 && this.h != null) {
            int bottom = this.e.getBottom();
            int measuredHeight = getMeasuredHeight() - bottom;
            ac acVar = this.r;
            if (acVar.getVisibility() == 0) {
                int measuredHeight2 = acVar.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight2;
                acVar.layout(acVar.getLeft(), i5, acVar.getRight(), measuredHeight2 + i5);
            } else {
                ac acVar2 = this.n;
                if (acVar2.getVisibility() == 0) {
                    int measuredHeight3 = acVar2.getMeasuredHeight();
                    i5 = (measuredHeight + bottom) - measuredHeight3;
                    acVar2.layout(acVar2.getLeft(), i5, acVar2.getRight(), measuredHeight3 + i5);
                } else {
                    i5 = measuredHeight + bottom;
                }
            }
            LinearLayout linearLayout = this.c;
            int measuredHeight4 = linearLayout.getMeasuredHeight();
            int g = js8.g(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M != 3 && (imageView = this.h) != null) {
            int M = bm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = bm.M(80.0f);
            int M3 = bm.M(291.0f);
            w88 w88Var = this.R;
            if (w88Var.t0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(w88Var.t0, M3));
            }
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new r88(this), 0L, 1000L);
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
            mf4.g(e, true);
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
            mf4.g(e, true);
        }
    }

    public final void s() {
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        w88 w88Var = this.R;
        w88Var.B1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        ConnectionsManager.getInstance(w88.h0(w88Var)).sendRequest(tL_auth_resendCode, new zb5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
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
                            editTextBoldCursor.setCursorColor(nwb.x0(null, nwb.G6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
