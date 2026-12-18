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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hg8 extends r4b implements r18, c6c {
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
    public final lg8 U;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ac n;
    public final ac r;
    public final ig8 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public hg8(lg8 lg8Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.U = lg8Var;
        this.y = new Object();
        this.H = 60000;
        this.I = 15000;
        this.O = "";
        this.R = "*";
        this.P = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = j6c.x6;
        m7c.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = j6c.A6;
        nk4.w(textView2, i10, null, 1, 18.0f);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (on6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (on6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, zdf.r(-2, -2, i6));
            ImageView l = nk4.l(context, 2131232548);
            boolean z = on6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(l, zdf.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (on6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, zdf.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, zdf.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(l, zdf.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, zdf.r(-2, -2, 49));
            if (i == 1) {
                ImageView l2 = nk4.l(context, 2131232778);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.s(l2, i10, null, mode);
                frameLayout2.addView(l2, zdf.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232776);
                m7c.s(imageView, j6c.J9, null, mode);
                frameLayout2.addView(imageView, zdf.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(on6.M0(2131745170, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232777);
                m7c.s(imageView2, j6c.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, zdf.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(on6.M0(2131745164, null));
            }
            addView(textView2, zdf.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, zdf.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        ac acVar = new ac(context, (byte) 27);
        this.n = acVar;
        m7c.X(acVar, i9, null);
        acVar.setLineSpacing(cm.M(f), 1.0f);
        if (i == 3) {
            acVar.setTextSize(1, 14.0f);
            if (on6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(acVar, zdf.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(j6c.v0(null, j6c.Pi, false));
            paint2.setColor(j6c.v0(null, j6c.Qi, false));
            this.s = view;
            if (on6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            acVar.setGravity(i4);
            addView((View) view, zdf.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            acVar.setPadding(0, cm.M(f), 0, cm.M(10.0f));
            acVar.setTextSize(1, 15.0f);
            acVar.setGravity(49);
            addView(acVar, zdf.r(-2, -2, 49));
        }
        ac acVar2 = new ac(context, (byte) 28);
        this.r = acVar2;
        m7c.X(acVar2, j6c.k6, null);
        acVar2.setLineSpacing(cm.M(f), 1.0f);
        acVar2.setPadding(0, cm.M(f), 0, cm.M(10.0f));
        acVar2.setTextSize(1, 15.0f);
        acVar2.setGravity(49);
        if (i == 1) {
            acVar2.setText(on6.M0(2131751402, null));
        } else {
            acVar2.setText(on6.M0(2131751408, null));
        }
        addView(acVar2, zdf.r(-2, -2, 49));
        acVar2.setOnClickListener(new k67(this, (byte) 12));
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
                sb.append(om8.i(editTextBoldCursorArr[i].getText().toString(), false));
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
        lg8 lg8Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744347, null);
            alertDialog$Builder.j(on6.M0(2131751730, null), null);
            alertDialog$Builder.g(on6.M0(2131744365, null), new dg8(this, (byte) 0));
            lg8Var.showDialog(eeVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) lg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new hi2((byte) 0), 2);
        r();
        q();
        int i2 = this.P;
        if (i2 == 2) {
            cm.B3(false);
            v18.e().n(this, v18.l4);
        } else if (i2 == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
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
            if (i == v18.l4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == v18.m4) {
                String valueOf = String.valueOf(objArr[0]);
                if (cm.x(this.R, valueOf)) {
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
        int i = this.P;
        if (i == 2) {
            cm.B3(false);
            v18.e().n(this, v18.l4);
        } else if (i == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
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
            cm.C3(this.c);
            return;
        }
        this.N = true;
        int i2 = this.P;
        if (i2 == 2) {
            cm.B3(false);
            v18.e().n(this, v18.l4);
        } else if (i2 == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
        }
        this.M = false;
        lg8 lg8Var = this.U;
        lg8Var.Y1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        lg8Var.J1();
        i = ((e) lg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new ym7(this, verifyphone, (byte) 4), 2);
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
                    cm.H3(this.d[length]);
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
                cm.B3(true);
                v18.e().a(this, v18.l4);
            } else if (i9 == 3) {
                cm.A3(true);
                v18.e().a(this, v18.m4);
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
                    int i14 = j6c.A6;
                    m7c.X(editTextBoldCursor, i14, null);
                    m7c.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(cm.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232714).mutate();
                    m7c.x(this, mutate, j6c.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(cm.o());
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
                    this.c.addView(editTextBoldCursor2, zdf.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new fg8(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                hg8 hg8Var = hg8.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = hg8Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = hg8Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    hg8Var.d[i17].requestFocus();
                                    hg8Var.d[i17].dispatchKeyEvent(keyEvent);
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
            ig8 ig8Var = this.s;
            if (ig8Var != null) {
                if (this.Q != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                ig8Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String i15 = cyb.i(new StringBuilder("+"), this.a, om8.g());
            if (i9 == 2) {
                charSequence = cm.V2(on6.a0("SentSmsCode", null, 2131745165, on6.a(i15)));
            } else if (i9 == 3) {
                charSequence = cm.V2(on6.a0("SentCallCode", null, 2131745168, on6.a(i15)));
            } else if (i9 == 4) {
                charSequence = cm.V2(on6.a0("SentCallOnly", null, 2131745167, on6.a(i15)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                cm.H3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                cm.w1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.J = System.currentTimeMillis();
            ac acVar = this.r;
            ac acVar2 = this.n;
            if (i9 == 3) {
                int i16 = this.Q;
                i2 = 2;
                if (i16 == 4 || i16 == 2) {
                    acVar.setVisibility(8);
                    acVar2.setVisibility(0);
                    int i17 = this.Q;
                    if (i17 == 4) {
                        acVar2.setText(on6.a0("CallText", null, 2131752576, 1, 0));
                    } else if (i17 == 2) {
                        acVar2.setText(on6.a0("SmsText", null, 2131744893, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i2 = 2;
            }
            if (i9 == i2) {
                int i18 = this.Q;
                i3 = 0;
                if (i18 == 4 || i18 == 3) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    acVar2.setText(on6.a0("CallText", null, 2131752576, objArr));
                    if (this.H < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    acVar.setVisibility(i6);
                    if (this.H < 1000) {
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
            if (i9 == 4 && this.Q == 2) {
                Object[] objArr2 = new Object[2];
                objArr2[i3] = 2;
                objArr2[1] = 0;
                acVar2.setText(on6.a0("SmsText", null, 2131744893, objArr2));
                if (this.H < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                acVar.setVisibility(i4);
                if (this.H < 1000) {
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
        this.I = 15000;
        this.x = new Timer();
        this.K = System.currentTimeMillis();
        this.x.schedule(new r24(this, (byte) 2), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.P != 3 && this.h != null) {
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
            int g = wz8.g(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.P != 3 && (imageView = this.h) != null) {
            int M = cm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = cm.M(80.0f);
            int M3 = cm.M(291.0f);
            lg8 lg8Var = this.U;
            if (lg8Var.w0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(lg8Var.w0, M3));
            }
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new gg8(this), 0L, 1000L);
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
            pj4.g(e, true);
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
            pj4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.N = true;
        lg8 lg8Var = this.U;
        lg8Var.J1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) lg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new sh5(this, bundle, tL_auth_resendCode, (byte) 28), 2);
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
                            editTextBoldCursor.setCursorColor(j6c.v0(null, j6c.A6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
