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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t68 extends iqa implements ss7, tue {
    public int H;
    public int I;
    public double J;
    public double K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public final int P;
    public int Q;
    public String R;
    public int S;
    public int T;
    public final x68 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final s47 n;
    public final s47 r;
    public final u68 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public t68(x68 x68Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.U = x68Var;
        this.y = new Object();
        this.H = 60000;
        this.I = 15000;
        this.O = "";
        this.R = "*";
        this.P = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = ave.x6;
        bwe.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = ave.A6;
        of4.x(textView2, i10, null, 1, 18.0f);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (rf6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, g2i.r(-2, -2, i6));
            ImageView m = of4.m(context, 2131232549);
            boolean z = rf6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(m, g2i.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (rf6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, g2i.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, g2i.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(m, g2i.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, g2i.r(-2, -2, 49));
            if (i == 1) {
                ImageView m2 = of4.m(context, 2131232779);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.s(m2, i10, null, mode);
                frameLayout2.addView(m2, g2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232777);
                bwe.s(imageView, ave.J9, null, mode);
                frameLayout2.addView(imageView, g2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(rf6.M0(2131745095, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232778);
                bwe.s(imageView2, ave.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, g2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(rf6.M0(2131745089, null));
            }
            addView(textView2, g2i.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, g2i.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, g2i.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        s47 s47Var = new s47(context, (byte) 1);
        this.n = s47Var;
        bwe.X(s47Var, i9, null);
        s47Var.setLineSpacing(pm.M(f), 1.0f);
        if (i == 3) {
            s47Var.setTextSize(1, 14.0f);
            if (rf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(s47Var, g2i.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(ave.v0(null, ave.Pi, false));
            paint2.setColor(ave.v0(null, ave.Qi, false));
            this.s = view;
            if (rf6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            s47Var.setGravity(i4);
            addView((View) view, g2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            s47Var.setPadding(0, pm.M(f), 0, pm.M(10.0f));
            s47Var.setTextSize(1, 15.0f);
            s47Var.setGravity(49);
            addView(s47Var, g2i.r(-2, -2, 49));
        }
        s47 s47Var2 = new s47(context, (byte) 2);
        this.r = s47Var2;
        bwe.X(s47Var2, ave.k6, null);
        s47Var2.setLineSpacing(pm.M(f), 1.0f);
        s47Var2.setPadding(0, pm.M(f), 0, pm.M(10.0f));
        s47Var2.setTextSize(1, 15.0f);
        s47Var2.setGravity(49);
        if (i == 1) {
            s47Var2.setText(rf6.M0(2131751366, null));
        } else {
            s47Var2.setText(rf6.M0(2131751372, null));
        }
        addView(s47Var2, g2i.r(-2, -2, 49));
        s47Var2.setOnClickListener(new ln6(this, (byte) 14));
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
                sb.append(oc8.i(editTextBoldCursorArr[i].getText().toString(), false));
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
        int i;
        x68 x68Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131744241, null);
            alertDialog$Builder.j(rf6.M0(2131751694, null), null);
            alertDialog$Builder.g(rf6.M0(2131744259, null), new p68(this, (byte) 0));
            x68Var.showDialog(bfVar);
            return false;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code_hash = this.b;
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new mf1((byte) 2), 2);
        r();
        q();
        int i2 = this.P;
        if (i2 == 2) {
            pm.D3(false);
            ws7.e().n(this, ws7.p4);
        } else if (i2 == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
        }
        this.M = false;
        return true;
    }

    @Override
    public final void d() {
        this.N = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.M && (editTextBoldCursorArr = this.d) != null) {
            if (i == ws7.p4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == ws7.q4) {
                String valueOf = String.valueOf(objArr[0]);
                if (pm.x(this.R, valueOf)) {
                    this.L = true;
                    this.d[0].setText(valueOf);
                    this.L = false;
                    h(null);
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = this.P;
        if (i == 2) {
            pm.D3(false);
            ws7.e().n(this, ws7.p4);
        } else if (i == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
        }
        this.M = false;
        r();
        q();
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.N) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            pm.E3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            pm.D3(false);
            ws7.e().n(this, ws7.p4);
        } else if (i2 == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
        }
        this.M = false;
        x68 x68Var = this.U;
        x68Var.Y1(true, true);
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code = code;
        tLMethod.phone_code_hash = this.b;
        r();
        x68Var.J1();
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pa7(this, tLMethod, (byte) 6), 2);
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
                    pm.J3(this.d[length]);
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
            this.M = true;
            int i9 = this.P;
            if (i9 == 2) {
                pm.D3(true);
                ws7.e().a(this, ws7.p4);
            } else if (i9 == 3) {
                pm.C3(true);
                ws7.e().a(this, ws7.q4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i10 = bundle.getInt("timeout");
            this.H = i10;
            this.T = i10;
            this.Q = bundle.getInt("nextType");
            this.R = bundle.getString("pattern");
            int i11 = bundle.getInt("length");
            this.S = i11;
            if (i11 == 0) {
                i11 = 5;
                this.S = 5;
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
                for (final int i13 = 0; i13 < this.S; i13++) {
                    this.d[i13] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i13];
                    int i14 = ave.A6;
                    bwe.X(editTextBoldCursor, i14, null);
                    bwe.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(pm.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232715).mutate();
                    bwe.x(this, mutate, ave.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(pm.o());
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
                    if (i13 != this.S - 1) {
                        i = 7;
                    } else {
                        i = 0;
                    }
                    this.c.addView(editTextBoldCursor2, g2i.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new r68(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                t68 t68Var = t68.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = t68Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = t68Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    t68Var.d[i17].requestFocus();
                                    t68Var.d[i17].dispatchKeyEvent(keyEvent);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                    this.d[i13].setOnEditorActionListener(new u6(this, (byte) 20));
                }
            }
            u68 u68Var = this.s;
            if (u68Var != null) {
                if (this.Q != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                u68Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String m = loa.m(new StringBuilder("+"), this.a, oc8.g());
            if (i9 == 2) {
                charSequence = pm.X2(rf6.a0("SentSmsCode", null, 2131745090, rf6.a(m)));
            } else if (i9 == 3) {
                charSequence = pm.X2(rf6.a0("SentCallCode", null, 2131745093, rf6.a(m)));
            } else if (i9 == 4) {
                charSequence = pm.X2(rf6.a0("SentCallOnly", null, 2131745092, rf6.a(m)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                pm.J3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                pm.x1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.J = System.currentTimeMillis();
            s47 s47Var = this.r;
            s47 s47Var2 = this.n;
            if (i9 == 3) {
                int i15 = this.Q;
                i2 = 2;
                if (i15 == 4 || i15 == 2) {
                    s47Var.setVisibility(8);
                    s47Var2.setVisibility(0);
                    int i16 = this.Q;
                    if (i16 == 4) {
                        s47Var2.setText(rf6.a0("CallText", null, 2131752544, 1, 0));
                    } else if (i16 == 2) {
                        s47Var2.setText(rf6.a0("SmsText", null, 2131744787, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i2 = 2;
            }
            if (i9 == i2) {
                int i17 = this.Q;
                i3 = 0;
                if (i17 == 4 || i17 == 3) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    s47Var2.setText(rf6.a0("CallText", null, 2131752544, objArr));
                    if (this.H < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    s47Var.setVisibility(i6);
                    if (this.H < 1000) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    s47Var2.setVisibility(i7);
                    p();
                    return;
                }
            } else {
                i3 = 0;
            }
            if (i9 == 4 && this.Q == 2) {
                Object[] objArr2 = new Object[2];
                objArr2[i3] = 2;
                objArr2[1] = 0;
                s47Var2.setText(rf6.a0("SmsText", null, 2131744787, objArr2));
                if (this.H < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                s47Var.setVisibility(i4);
                if (this.H < 1000) {
                    i5 = 8;
                } else {
                    i5 = i3;
                }
                s47Var2.setVisibility(i5);
                p();
                return;
            }
            s47Var2.setVisibility(8);
            s47Var.setVisibility(8);
            o();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.I = 15000;
        this.x = new Timer();
        this.K = System.currentTimeMillis();
        this.x.schedule(new s68(this, (byte) 0), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.P != 3 && this.h != null) {
            int bottom = this.e.getBottom();
            int measuredHeight = getMeasuredHeight() - bottom;
            s47 s47Var = this.r;
            if (s47Var.getVisibility() == 0) {
                int measuredHeight2 = s47Var.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight2;
                s47Var.layout(s47Var.getLeft(), i5, s47Var.getRight(), measuredHeight2 + i5);
            } else {
                s47 s47Var2 = this.n;
                if (s47Var2.getVisibility() == 0) {
                    int measuredHeight3 = s47Var2.getMeasuredHeight();
                    i5 = (measuredHeight + bottom) - measuredHeight3;
                    s47Var2.layout(s47Var2.getLeft(), i5, s47Var2.getRight(), measuredHeight3 + i5);
                } else {
                    i5 = measuredHeight + bottom;
                }
            }
            LinearLayout linearLayout = this.c;
            int measuredHeight4 = linearLayout.getMeasuredHeight();
            int h = qp8.h(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), h, linearLayout.getRight(), measuredHeight4 + h);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P != 3 && (imageView = this.h) != null) {
            int M = pm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = pm.M(80.0f);
            int M3 = pm.M(291.0f);
            x68 x68Var = this.U;
            if (x68Var.w0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(x68Var.w0, M3));
            }
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new s68(this, (byte) 1), 0L, 1000L);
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
            qe4.g(e, true);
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
            qe4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        x68 x68Var = this.U;
        x68Var.J1();
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code_hash = this.b;
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ub5(this, bundle, tLMethod, (byte) 28), 2);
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
                            editTextBoldCursor.setCursorColor(ave.v0(null, ave.A6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
