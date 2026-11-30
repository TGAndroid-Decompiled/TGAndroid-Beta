package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public class hu3 extends EditTextBoldCursor implements hn4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public enb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public fu3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final kqb a2;
    public int b2;
    public hd c2;
    public boolean d2;

    public hu3(Context context, kqb kqbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = kqbVar;
        int v0 = pqb.v0(pqb.Jd, kqbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(ipb ipbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        ot6.f(ipbVar, i, selectionEnd, getText(), this.X1);
        if (ipbVar == null) {
            Editable text = getText();
            for (sk2 sk2Var : (sk2[]) text.getSpans(i, selectionEnd, sk2.class)) {
                text.removeSpan(sk2Var);
            }
            z39[] z39VarArr = (z39[]) text.getSpans(i, selectionEnd, z39.class);
            for (int i2 = 0; i2 < z39VarArr.length; i2++) {
                text.removeSpan(z39VarArr[i2]);
                text.removeSpan(z39VarArr[i2].s);
                yk ykVar = z39VarArr[i2].w;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
            }
            if (z39VarArr.length > 0) {
                g(true);
            }
        }
        fu3 fu3Var = this.U1;
        if (fu3Var != null) {
            fu3Var.c();
        }
    }

    public zac B(String str) {
        return new zac(str, null);
    }

    public final void C() {
        int selectionEnd;
        int w0;
        int w02;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        Context context = getContext();
        gs3 gs3Var = new gs3(i, selectionEnd, this);
        jc jcVar = new jc((byte) 10);
        Pattern pattern = ij.a;
        if (context == null) {
            return;
        }
        kqb kqbVar = this.a2;
        int i2 = pqb.j5;
        if (kqbVar != null) {
            w0 = kqbVar.f(i2);
            w02 = kqbVar.f(pqb.h5);
            kqbVar.f(pqb.Aj);
            kqbVar.f(pqb.Ej);
            kqbVar.f(pqb.E8);
            kqbVar.f(pqb.G8);
            kqbVar.f(pqb.i6);
            kqbVar.f(pqb.Ji);
            kqbVar.f(pqb.Fi);
            kqbVar.f(pqb.Hi);
        } else {
            w0 = pqb.w0(null, i2, false);
            w02 = pqb.w0(null, pqb.h5, false);
            pqb.w0(null, pqb.Aj, false);
            pqb.w0(null, pqb.Ej, false);
            pqb.w0(null, pqb.E8, false);
            pqb.w0(null, pqb.G8, false);
            pqb.w0(null, pqb.i6, false);
            pqb.w0(null, pqb.Ji, false);
            pqb.w0(null, pqb.Fi, false);
            pqb.w0(null, pqb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        cs7 cs7Var = new cs7(context, kqbVar);
        cs7Var.setTextColor(i3);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(31);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new ag((byte) 14));
        cs7 cs7Var2 = new cs7(context, kqbVar);
        cs7Var2.setTextColor(i3);
        cs7Var2.setTextOffset(-gl.M(10.0f));
        cs7Var2.setItemCount(5);
        cs7Var2.setMinValue(0);
        cs7Var2.setMaxValue(239);
        cs7Var2.setValue(120);
        cs7Var2.setWrapSelectorWheel(false);
        cs7Var2.setFormatter(new vg(calendar, i5, (byte) 0));
        cs7 cs7Var3 = new cs7(context, kqbVar);
        cs7Var3.setContentDescriptionCallback(new rb((byte) 1));
        cs7Var3.setWrapSelectorWheel(true);
        cs7Var3.setAllItemsCount(24);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextColor(i3);
        cs7Var3.setTextOffset(gl.M(10.0f));
        cs7Var3.setMinValue(0);
        cs7Var3.setMaxValue(23);
        cs7Var3.setFormatter(new ag((byte) 15));
        cs7 cs7Var4 = new cs7(context, kqbVar);
        cs7Var4.setContentDescriptionCallback(new rb((byte) 2));
        cs7Var4.setWrapSelectorWheel(true);
        cs7Var4.setAllItemsCount(60);
        cs7Var4.setItemCount(5);
        cs7Var4.setTextColor(i3);
        cs7Var4.setTextOffset(-gl.M(10.0f));
        cs7Var4.setMinValue(0);
        cs7Var4.setMaxValue(59);
        cs7Var4.setValue(0);
        cs7Var4.setFormatter(new ag((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        cs7Var4.setValue(calendar.get(12));
        cs7Var3.setValue(calendar.get(11));
        cs7Var.setValue(calendar.get(5));
        cs7Var2.setValue(calendar.get(2) + 120);
        enb enbVar = new enb(sc6.a0(null, null, 2131742406, "", "").trim(), 16.0f, null);
        enbVar.o(gl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        enbVar.a();
        enbVar.l(1);
        enbVar.m(i3);
        enb enbVar2 = new enb(":", 18.0f, null);
        enbVar2.o(gl.M(100.0f));
        enbVar2.a();
        enbVar2.l(1);
        enbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ji jiVar = new ji(context, cs7Var2, cs7Var, cs7Var3, cs7Var4);
        jiVar.setOrientation(1);
        frameLayout.addView(jiVar, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jiVar.addView(frameLayout2, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131746055, null));
        textView.setTextColor(i3);
        ks2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, enbVar2, cs7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        jiVar.addView(f7Var, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d51 d51Var = new d51(kqbVar, context, true);
        wg wgVar = new wg(d51Var, cs7Var, cs7Var2, cs7Var3, cs7Var4);
        f7Var.addView(cs7Var, que.l(0.2f, 0, 270));
        f7Var.addView(cs7Var2, que.l(0.4f, 0, 270));
        f7Var.addView(cs7Var3, que.l(0.2f, 0, 270));
        f7Var.addView(cs7Var4, que.l(0.2f, 0, 270));
        cs7Var.setOnValueChangedListener(wgVar);
        cs7Var2.setOnValueChangedListener(wgVar);
        cs7Var3.setOnValueChangedListener(wgVar);
        cs7Var4.setOnValueChangedListener(wgVar);
        boolean[] zArr = {true};
        d51Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        d51Var.f();
        jiVar.addView(d51Var, que.t(-1, 48, 83, 16, 15, 16, 16));
        d51Var.setOnClickListener(new xg(zArr, cs7Var, cs7Var2, cs7Var3, cs7Var4, gs3Var, new int[1], wbdVar));
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = frameLayout;
        nx0Var.show();
        nx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 4));
        nx0Var.s0(i4);
        nx0Var.K(i4);
        ij.c(d51Var, cs7Var, cs7Var2, cs7Var3, cs7Var4);
    }

    public final void D(s72 s72Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        I(sc6.M0(2131751701, null), sc6.M0(2131743564, null), "http://", true, this.d2, new fz0(this, i, selectionEnd, s72Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        kqb kqbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            A(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            A(new ipb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            A(new ipb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            A(new ipb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            D(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            A(new ipb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            A(new ipb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            A(new ipb(obj6, 0));
            h();
            return true;
        } else if (i == 2131296504) {
            int i2 = this.V1;
            if (i2 >= 0 && (selectionEnd2 = this.W1) >= 0) {
                this.W1 = -1;
                this.V1 = -1;
            } else {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            }
            int e = z39.e(getText(), i2, selectionEnd2, false);
            if (e >= 0) {
                setSelection(e);
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            g(true);
            h();
            return true;
        } else if (i == 2131296495) {
            C();
            return true;
        } else if (i != 2131296513) {
            return false;
        } else {
            int i3 = this.V1;
            if (i3 >= 0 && (selectionEnd = this.W1) >= 0) {
                this.W1 = -1;
                this.V1 = -1;
            } else {
                i3 = getSelectionStart();
                selectionEnd = getSelectionEnd();
            }
            CharSequence subSequence = getText().subSequence(i3, selectionEnd);
            e S = LaunchActivity.S();
            Context context = getContext();
            if (S != null) {
                kqbVar = S.getResourceProvider();
            } else {
                kqbVar = null;
            }
            ?? oy0Var = new oy0(context, null, false, false, 2, kqbVar);
            kqb kqbVar2 = kqbVar;
            oy0Var.b2 = 1;
            oy0Var.c2 = new String[]{"formal", "neutral", "casual"};
            oy0Var.d2 = new String[]{"Formal", "Neutral", "Casual"};
            oy0Var.f2 = true;
            oy0Var.g2 = -1;
            ImageView imageView = new ImageView(context);
            oy0Var.S1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = pqb.G6;
            nrb.s(imageView, i4, kqbVar2, PorterDuff.Mode.SRC_ATOP);
            hf0 f0 = pqb.f0(pqb.p1(0.1f, pqb.v0(i4, oy0Var.J0)), 1, -1);
            jrb K = nrb.K(0.1f, i4);
            imageView.setBackground(f0);
            nrb.j(imageView, f0, null, K, kqbVar2);
            oy0Var.o1.addView(imageView, que.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            g1f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new k6c(oy0Var, (byte) 2));
            String H0 = i6c.H0();
            oy0Var.a2 = H0;
            if (H0 == null) {
                oy0Var.a2 = r7c.i();
            }
            oy0Var.F1 = false;
            oy0Var.E1 = gl.M(12.0f);
            int i5 = pqb.a7;
            oy0Var.s0(pqb.v0(i5, oy0Var.J0));
            FrameLayout frameLayout = new FrameLayout(context);
            oy0Var.T1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, pqb.v0(i5, oy0Var.J0)), pqb.v0(i5, oy0Var.J0), pqb.v0(i5, oy0Var.J0)}));
            d51 d51Var = new d51(kqbVar2, context, true);
            d51Var.setRoundRadius(24);
            oy0Var.U1 = d51Var;
            d51Var.setText(sc6.M0(2131747550, null));
            FrameLayout.LayoutParams d = que.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = oy0Var.u0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(d51Var, d);
            oy0Var.b.addView(frameLayout, que.e(-1, -2, 80));
            int i8 = oy0Var.u0;
            int M = gl.M(66.0f);
            l99 l99Var = oy0Var.n1;
            l99Var.setPadding(i8, 0, i8, M);
            l99Var.setClipToPadding(false);
            l99Var.u1();
            l99Var.setOnItemClickListener(new l0(oy0Var, kqbVar2, (byte) 23));
            ic3 ic3Var = new ic3();
            ic3Var.m = false;
            ic3Var.C = false;
            ic3Var.o(t43.h);
            ic3Var.n(350L);
            l99Var.setItemAnimator(ic3Var);
            oy0Var.e2.O(false);
            oy0Var.V1 = subSequence;
            ute.b(subSequence.toString(), new lvb(oy0Var, (byte) 3), new wtb((byte) 8), false);
            oy0Var.Y1 = new cu3(this, i3, selectionEnd);
            oy0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void I(String str, String str2, String str3, boolean z, boolean z2, gu3 gu3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        kqb kqbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final xs0 xs0Var = new xs0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        xs0Var.setTextSize(1, 18.0f);
        xs0Var.setText(str4);
        nrb.X(xs0Var, pqb.j5, kqbVar);
        xs0Var.setHintText(str2);
        nrb.l(xs0Var, 35, pqb.L6, kqbVar);
        xs0Var.setSingleLine(true);
        xs0Var.setFocusable(true);
        xs0Var.setTransformHintToHeader(true);
        nrb.F(xs0Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        xs0Var.setImeOptions(6);
        xs0Var.setBackgroundDrawable(null);
        xs0Var.requestFocus();
        xs0Var.setPadding(0, 0, 0, 0);
        nrb.C(xs0Var, pqb.lg, kqbVar);
        nrb.l(xs0Var, 36, pqb.mg, kqbVar);
        frameLayout.addView(xs0Var, que.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = pqb.o6;
        int v0 = pqb.v0(i2, kqbVar);
        nrb.X(textView, i2, kqbVar);
        int M = gl.M(6.0f);
        int p1 = pqb.p1(0.12f, v0);
        int p12 = pqb.p1(0.15f, v0);
        hf0 i0 = pqb.i0(M, M, M, M, p1, p12, p12);
        jrb K = nrb.K(0.12f, i2);
        jrb K2 = nrb.K(0.15f, i2);
        textView.setBackground(i0);
        nrb.j(textView, i0, K, K2, kqbVar);
        g1f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, que.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        dc7 dc7Var = new dc7(this, z, xs0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, xs0Var, dc7Var, (byte) 27));
        xs0Var.addTextChangedListener(new b7(dc7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                yc4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                xs0Var.setText(charSequence);
                xs0Var.setSelection(0, xs0Var.getText().length());
            }
        }
        dc7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(sc6.M0(2131747550, null), new w72(gu3Var, xs0Var, (byte) 28));
        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = hdVar;
            hdVar.setOnDismissListener(new o1(this, (byte) 18));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    xs0 xs0Var2 = xs0Var;
                    switch (b) {
                        case 0:
                            xs0Var2.requestFocus();
                            gl.F3(xs0Var2);
                            return;
                        default:
                            xs0Var2.requestFocus();
                            gl.F3(xs0Var2);
                            return;
                    }
                }
            });
            this.c2.q(250L);
        } else {
            alertDialog$Builder2.o().setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    xs0 xs0Var2 = xs0Var;
                    switch (b) {
                        case 0:
                            xs0Var2.requestFocus();
                            gl.F3(xs0Var2);
                            return;
                        default:
                            xs0Var2.requestFocus();
                            gl.F3(xs0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xs0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = gl.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = gl.M(36.0f);
            xs0Var.setLayoutParams(marginLayoutParams);
        }
        xs0Var.setSelection(0, xs0Var.getText().length());
    }

    @Override
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            ot6.f(new ipb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            fu3 fu3Var = this.U1;
            if (fu3Var != null) {
                fu3Var.c();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        ipb[] ipbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (ipb ipbVar : (ipb[]) text.getSpans(i2, min, ipb.class)) {
                hpb hpbVar = ipbVar.b;
                int i5 = hpbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(ipbVar);
                    int spanEnd = text.getSpanEnd(ipbVar);
                    text.removeSpan(ipbVar);
                    if (spanStart < i2) {
                        text.setSpan(new ipb(new hpb(hpbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new ipb(new hpb(hpbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        hpb hpbVar2 = new hpb(hpbVar);
                        hpbVar2.a = i6;
                        text.setSpan(new ipb(hpbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            fu3 fu3Var = this.U1;
            if (fu3Var != null) {
                fu3Var.c();
            }
        }
    }

    @Override
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                ipb[] ipbVarArr = (ipb[]) text.getSpans(max, min, ipb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < ipbVarArr.length; i7++) {
                            ipb ipbVar = ipbVarArr[i7];
                            int i8 = ipbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(ipbVar);
                                int spanEnd = text.getSpanEnd(ipbVarArr[i7]);
                                if (spanStart <= i6 && spanEnd > i6) {
                                    z = true;
                                    i6 = spanEnd;
                                }
                            }
                        }
                    }
                    if (i6 >= min) {
                        i3 |= i5;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    public boolean getAllowTextEntitiesIntersection() {
        return this.X1;
    }

    public String getCaption() {
        return this.N1;
    }

    @Override
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int v0 = pqb.v0(pqb.Jd, this.a2);
            this.b2 = v0;
            this.E = v0;
        }
        canvas.save();
        canvas.translate(0.0f, this.P);
        super.onDraw(canvas);
        try {
            if (this.O1 != null && this.Q1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.T1);
                canvas.save();
                canvas.translate(this.R1, this.S1);
                this.O1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + gl.M(1.0f), 1.0f, this.T1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.N1)) {
            v4Var.l(this.N1);
        }
        ArrayList d = v4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            s4 s4Var = (s4) d.get(i);
            if (s4Var.a() == 268435456) {
                v4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) s4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            v4Var.b(new s4(2131296510, sc6.M0(2131744911, null)));
            v4Var.b(new s4(2131296493, sc6.M0(2131753656, null)));
            v4Var.b(new s4(2131296499, sc6.M0(2131748833, null)));
            v4Var.b(new s4(2131296501, sc6.M0(2131748096, null)));
            v4Var.b(new s4(2131296511, sc6.M0(2131744082, null)));
            v4Var.b(new s4(2131296514, sc6.M0(2131743536, null)));
            v4Var.b(new s4(2131296500, sc6.M0(2131751701, null)));
            v4Var.b(new s4(2131296505, sc6.M0(2131746056, null)));
            v4Var.b(new s4(2131296495, sc6.M0(2131750542, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int indexOf;
        int i3;
        boolean z;
        try {
            if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Z1 = z;
            super.onMeasure(i, i2);
            if (this.Z1) {
                this.Y1 = getLineCount();
            }
            this.Z1 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(51.0f));
            yc4.g(e, true);
        }
        this.O1 = null;
        String str = this.N1;
        if (str != null && str.length() > 0) {
            Editable text = getText();
            if (text.length() > 1 && text.charAt(0) == '@' && (indexOf = TextUtils.indexOf((CharSequence) text, ' ')) != -1) {
                TextPaint paint = getPaint();
                CharSequence subSequence = text.subSequence(0, indexOf + 1);
                int ceil = (int) Math.ceil(paint.measureText(text, 0, i3));
                this.Q1 = subSequence.length();
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ceil;
                CharSequence ellipsize = TextUtils.ellipsize(this.N1, paint, measuredWidth, TextUtils.TruncateAt.END);
                this.R1 = ceil;
                try {
                    StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.O1 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        this.R1 = (int) (this.R1 + (-this.O1.getLineLeft(0)));
                    }
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + gl.M(0.5f);
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qx2.a(primaryClip.getItemAt(0).getHtmlText()));
                    yv3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                    if (gmVarArr != null) {
                        for (gm gmVar : gmVarArr) {
                            gmVar.applyFontMetrics(getPaint().getFontMetricsInt(), vl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    y39[] y39VarArr = (y39[]) getText().getSpans(max, min, y39.class);
                    if (y39VarArr != null && y39VarArr.length > 0) {
                        y39[] y39VarArr2 = (y39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), y39.class);
                        for (int i2 = 0; i2 < y39VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(y39VarArr2[i2]);
                            spannableStringBuilder.removeSpan(y39VarArr2[i2].a);
                        }
                    } else {
                        z39.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max2, min2));
                    gl.X(getContext()).closeContextMenu();
                    yl4 yl4Var = this.Z0;
                    if (yl4Var != null) {
                        yl4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max3, min3));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (max3 != 0) {
                        spannableStringBuilder2.append(getText().subSequence(0, max3));
                    }
                    if (min3 != getText().length()) {
                        spannableStringBuilder2.append(getText().subSequence(min3, getText().length()));
                    }
                    setText(spannableStringBuilder2);
                    setSelection(max3, max3);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        try {
            super.onWindowFocusChanged(z);
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!H(i) && !super.performAccessibilityAction(i, bundle)) {
            return false;
        }
        return true;
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.X1 = z;
    }

    public void setCaption(String str) {
        String str2 = this.N1;
        if ((str2 != null && str2.length() != 0) || (str != null && str.length() != 0)) {
            String str3 = this.N1;
            if (str3 == null || !str3.equals(str)) {
                this.N1 = str;
                if (str != null) {
                    this.N1 = str.replace('\n', ' ');
                }
                requestLayout();
            }
        }
    }

    public void setDelegate(fu3 fu3Var) {
        this.U1 = fu3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new enb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new bu3(new eu3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new bu3(new eu3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}
