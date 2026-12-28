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
public final class q98 extends fva implements uv7, tie {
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
    public final u98 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final l77 n;
    public final l77 r;
    public final r98 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public q98(u98 u98Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.U = u98Var;
        this.y = new Object();
        this.H = 60000;
        this.I = 15000;
        this.O = "";
        this.R = "*";
        this.P = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = aje.x6;
        cke.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = aje.A6;
        rh4.w(textView2, i10, null, 1, 18.0f);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (ki6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (ki6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, nqh.r(-2, -2, i6));
            ImageView l = rh4.l(context, 2131232549);
            boolean z = ki6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(l, nqh.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (ki6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, nqh.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, nqh.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(l, nqh.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, nqh.r(-2, -2, 49));
            if (i == 1) {
                ImageView l2 = rh4.l(context, 2131232779);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.s(l2, i10, null, mode);
                frameLayout2.addView(l2, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232777);
                cke.s(imageView, aje.J9, null, mode);
                frameLayout2.addView(imageView, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(ki6.M0(2131745128, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232778);
                cke.s(imageView2, aje.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(ki6.M0(2131745122, null));
            }
            addView(textView2, nqh.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, nqh.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        l77 l77Var = new l77(context, (byte) 1);
        this.n = l77Var;
        cke.X(l77Var, i9, null);
        l77Var.setLineSpacing(nm.M(f), 1.0f);
        if (i == 3) {
            l77Var.setTextSize(1, 14.0f);
            if (ki6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(l77Var, nqh.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(aje.v0(null, aje.Pi, false));
            paint2.setColor(aje.v0(null, aje.Qi, false));
            this.s = view;
            if (ki6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            l77Var.setGravity(i4);
            addView((View) view, nqh.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            l77Var.setPadding(0, nm.M(f), 0, nm.M(10.0f));
            l77Var.setTextSize(1, 15.0f);
            l77Var.setGravity(49);
            addView(l77Var, nqh.r(-2, -2, 49));
        }
        l77 l77Var2 = new l77(context, (byte) 2);
        this.r = l77Var2;
        cke.X(l77Var2, aje.k6, null);
        l77Var2.setLineSpacing(nm.M(f), 1.0f);
        l77Var2.setPadding(0, nm.M(f), 0, nm.M(10.0f));
        l77Var2.setTextSize(1, 15.0f);
        l77Var2.setGravity(49);
        if (i == 1) {
            l77Var2.setText(ki6.M0(2131751366, null));
        } else {
            l77Var2.setText(ki6.M0(2131751372, null));
        }
        addView(l77Var2, nqh.r(-2, -2, 49));
        l77Var2.setOnClickListener(new hq6(this, (byte) 14));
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
                sb.append(sf8.i(editTextBoldCursorArr[i].getText().toString(), false));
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
        u98 u98Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
            String M0 = ki6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131744276, null);
            alertDialog$Builder.j(ki6.M0(2131751694, null), null);
            alertDialog$Builder.g(ki6.M0(2131744294, null), new m98(this, (byte) 0));
            u98Var.showDialog(zeVar);
            return false;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code_hash = this.b;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ag1((byte) 2), 2);
        s();
        r();
        int i2 = this.P;
        if (i2 == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i2 == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.M && (editTextBoldCursorArr = this.d) != null) {
            if (i == yv7.p4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == yv7.q4) {
                String valueOf = String.valueOf(objArr[0]);
                if (nm.x(this.R, valueOf)) {
                    this.L = true;
                    this.d[0].setText(valueOf);
                    this.L = false;
                    h(null);
                }
            }
        }
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public final void f() {
        int i = this.P;
        if (i == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        s();
        r();
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.N) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            nm.E3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            nm.D3(false);
            yv7.e().n(this, yv7.p4);
        } else if (i2 == 3) {
            nm.C3(false);
            yv7.e().n(this, yv7.q4);
        }
        this.M = false;
        u98 u98Var = this.U;
        u98Var.Y1(true, true);
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code = code;
        tLMethod.phone_code_hash = this.b;
        s();
        u98Var.J1();
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new eh7(this, tLMethod, (byte) 5), 2);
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
                    nm.J3(this.d[length]);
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
                nm.D3(true);
                yv7.e().a(this, yv7.p4);
            } else if (i9 == 3) {
                nm.C3(true);
                yv7.e().a(this, yv7.q4);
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
                    int i14 = aje.A6;
                    cke.X(editTextBoldCursor, i14, null);
                    cke.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(nm.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232715).mutate();
                    cke.x(this, mutate, aje.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(nm.o());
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
                    this.c.addView(editTextBoldCursor2, nqh.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new o98(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                q98 q98Var = q98.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = q98Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = q98Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    q98Var.d[i17].requestFocus();
                                    q98Var.d[i17].dispatchKeyEvent(keyEvent);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                    this.d[i13].setOnEditorActionListener(new s6(this, (byte) 20));
                }
            }
            r98 r98Var = this.s;
            if (r98Var != null) {
                if (this.Q != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                r98Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String l = emb.l(new StringBuilder("+"), this.a, sf8.g());
            if (i9 == 2) {
                charSequence = nm.X2(ki6.a0("SentSmsCode", null, 2131745123, ki6.a(l)));
            } else if (i9 == 3) {
                charSequence = nm.X2(ki6.a0("SentCallCode", null, 2131745126, ki6.a(l)));
            } else if (i9 == 4) {
                charSequence = nm.X2(ki6.a0("SentCallOnly", null, 2131745125, ki6.a(l)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                nm.J3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                nm.x1(editTextBoldCursorArr4[0]);
            }
            s();
            r();
            this.J = System.currentTimeMillis();
            l77 l77Var = this.r;
            l77 l77Var2 = this.n;
            if (i9 == 3) {
                int i15 = this.Q;
                i2 = 2;
                if (i15 == 4 || i15 == 2) {
                    l77Var.setVisibility(8);
                    l77Var2.setVisibility(0);
                    int i16 = this.Q;
                    if (i16 == 4) {
                        l77Var2.setText(ki6.a0("CallText", null, 2131752544, 1, 0));
                    } else if (i16 == 2) {
                        l77Var2.setText(ki6.a0("SmsText", null, 2131744822, 1, 0));
                    }
                    q();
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
                    l77Var2.setText(ki6.a0("CallText", null, 2131752544, objArr));
                    if (this.H < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    l77Var.setVisibility(i6);
                    if (this.H < 1000) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    l77Var2.setVisibility(i7);
                    q();
                    return;
                }
            } else {
                i3 = 0;
            }
            if (i9 == 4 && this.Q == 2) {
                Object[] objArr2 = new Object[2];
                objArr2[i3] = 2;
                objArr2[1] = 0;
                l77Var2.setText(ki6.a0("SmsText", null, 2131744822, objArr2));
                if (this.H < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                l77Var.setVisibility(i4);
                if (this.H < 1000) {
                    i5 = 8;
                } else {
                    i5 = i3;
                }
                l77Var2.setVisibility(i5);
                q();
                return;
            }
            l77Var2.setVisibility(8);
            l77Var.setVisibility(8);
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
        this.x.schedule(new r04(this, (byte) 2), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.P != 3 && this.h != null) {
            int bottom = this.e.getBottom();
            int measuredHeight = getMeasuredHeight() - bottom;
            l77 l77Var = this.r;
            if (l77Var.getVisibility() == 0) {
                int measuredHeight2 = l77Var.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight2;
                l77Var.layout(l77Var.getLeft(), i5, l77Var.getRight(), measuredHeight2 + i5);
            } else {
                l77 l77Var2 = this.n;
                if (l77Var2.getVisibility() == 0) {
                    int measuredHeight3 = l77Var2.getMeasuredHeight();
                    i5 = (measuredHeight + bottom) - measuredHeight3;
                    l77Var2.layout(l77Var2.getLeft(), i5, l77Var2.getRight(), measuredHeight3 + i5);
                } else {
                    i5 = measuredHeight + bottom;
                }
            }
            LinearLayout linearLayout = this.c;
            int measuredHeight4 = linearLayout.getMeasuredHeight();
            int h = vs8.h(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), h, linearLayout.getRight(), measuredHeight4 + h);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P != 3 && (imageView = this.h) != null) {
            int M = nm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = nm.M(80.0f);
            int M3 = nm.M(291.0f);
            u98 u98Var = this.U;
            if (u98Var.w0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(u98Var.w0, M3));
            }
        }
    }

    public final void q() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new p98(this), 0L, 1000L);
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void s() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void t() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        u98 u98Var = this.U;
        u98Var.J1();
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.a;
        tLMethod.phone_code_hash = this.b;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new me5(this, bundle, tLMethod, (byte) 25), 2);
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
                            editTextBoldCursor.setCursorColor(aje.v0(null, aje.A6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
