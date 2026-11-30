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
public class lu3 extends EditTextBoldCursor implements mn4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public mob P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public ju3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final trb a2;
    public int b2;
    public id c2;
    public boolean d2;

    public lu3(Context context, trb trbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = trbVar;
        int v0 = xrb.v0(xrb.Jd, trbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(qqb qqbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        qu6.f(qqbVar, i, selectionEnd, getText(), this.X1);
        if (qqbVar == null) {
            Editable text = getText();
            for (tk2 tk2Var : (tk2[]) text.getSpans(i, selectionEnd, tk2.class)) {
                text.removeSpan(tk2Var);
            }
            f59[] f59VarArr = (f59[]) text.getSpans(i, selectionEnd, f59.class);
            for (int i2 = 0; i2 < f59VarArr.length; i2++) {
                text.removeSpan(f59VarArr[i2]);
                text.removeSpan(f59VarArr[i2].s);
                zk zkVar = f59VarArr[i2].w;
                if (zkVar != null) {
                    text.removeSpan(zkVar);
                }
            }
            if (f59VarArr.length > 0) {
                g(true);
            }
        }
        ju3 ju3Var = this.U1;
        if (ju3Var != null) {
            ju3Var.n();
        }
    }

    public gcc B(String str) {
        return new gcc(str, null);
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
        ks3 ks3Var = new ks3(i, selectionEnd, this);
        kc kcVar = new kc((byte) 10);
        Pattern pattern = jj.a;
        if (context == null) {
            return;
        }
        trb trbVar = this.a2;
        int i2 = xrb.j5;
        if (trbVar != null) {
            w0 = trbVar.f(i2);
            w02 = trbVar.f(xrb.h5);
            trbVar.f(xrb.Aj);
            trbVar.f(xrb.Ej);
            trbVar.f(xrb.E8);
            trbVar.f(xrb.G8);
            trbVar.f(xrb.i6);
            trbVar.f(xrb.Ji);
            trbVar.f(xrb.Fi);
            trbVar.f(xrb.Hi);
        } else {
            w0 = xrb.w0(null, i2, false);
            w02 = xrb.w0(null, xrb.h5, false);
            xrb.w0(null, xrb.Aj, false);
            xrb.w0(null, xrb.Ej, false);
            xrb.w0(null, xrb.E8, false);
            xrb.w0(null, xrb.G8, false);
            xrb.w0(null, xrb.i6, false);
            xrb.w0(null, xrb.Ji, false);
            xrb.w0(null, xrb.Fi, false);
            xrb.w0(null, xrb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        pdd pddVar = new pdd(context, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        kt7 kt7Var = new kt7(context, trbVar);
        kt7Var.setTextColor(i3);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        kt7Var.setMinValue(1);
        kt7Var.setMaxValue(31);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new bg((byte) 14));
        kt7 kt7Var2 = new kt7(context, trbVar);
        kt7Var2.setTextColor(i3);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        kt7Var2.setItemCount(5);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(239);
        kt7Var2.setValue(120);
        kt7Var2.setWrapSelectorWheel(false);
        kt7Var2.setFormatter(new wg(calendar, i5, (byte) 0));
        kt7 kt7Var3 = new kt7(context, trbVar);
        kt7Var3.setContentDescriptionCallback(new sb((byte) 1));
        kt7Var3.setWrapSelectorWheel(true);
        kt7Var3.setAllItemsCount(24);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextColor(i3);
        kt7Var3.setTextOffset(hl.M(10.0f));
        kt7Var3.setMinValue(0);
        kt7Var3.setMaxValue(23);
        kt7Var3.setFormatter(new bg((byte) 15));
        kt7 kt7Var4 = new kt7(context, trbVar);
        kt7Var4.setContentDescriptionCallback(new sb((byte) 2));
        kt7Var4.setWrapSelectorWheel(true);
        kt7Var4.setAllItemsCount(60);
        kt7Var4.setItemCount(5);
        kt7Var4.setTextColor(i3);
        kt7Var4.setTextOffset(-hl.M(10.0f));
        kt7Var4.setMinValue(0);
        kt7Var4.setMaxValue(59);
        kt7Var4.setValue(0);
        kt7Var4.setFormatter(new bg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        kt7Var4.setValue(calendar.get(12));
        kt7Var3.setValue(calendar.get(11));
        kt7Var.setValue(calendar.get(5));
        kt7Var2.setValue(calendar.get(2) + 120);
        mob mobVar = new mob(xd6.a0(null, null, 2131742333, "", "").trim(), 16.0f, null);
        mobVar.o(hl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar.a();
        mobVar.l(1);
        mobVar.m(i3);
        mob mobVar2 = new mob(":", 18.0f, null);
        mobVar2.o(hl.M(100.0f));
        mobVar2.a();
        mobVar2.l(1);
        mobVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ki kiVar = new ki(context, kt7Var2, kt7Var, kt7Var3, kt7Var4);
        kiVar.setOrientation(1);
        frameLayout.addView(kiVar, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        kiVar.addView(frameLayout2, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131746055, null));
        textView.setTextColor(i3);
        ls2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, mobVar2, kt7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        kiVar.addView(f7Var, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d51 d51Var = new d51(trbVar, context, true);
        xg xgVar = new xg(d51Var, kt7Var, kt7Var2, kt7Var3, kt7Var4);
        f7Var.addView(kt7Var, rwe.l(0.2f, 0, 270));
        f7Var.addView(kt7Var2, rwe.l(0.4f, 0, 270));
        f7Var.addView(kt7Var3, rwe.l(0.2f, 0, 270));
        f7Var.addView(kt7Var4, rwe.l(0.2f, 0, 270));
        kt7Var.setOnValueChangedListener(xgVar);
        kt7Var2.setOnValueChangedListener(xgVar);
        kt7Var3.setOnValueChangedListener(xgVar);
        kt7Var4.setOnValueChangedListener(xgVar);
        boolean[] zArr = {true};
        d51Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        d51Var.f();
        kiVar.addView(d51Var, rwe.t(-1, 48, 83, 16, 15, 16, 16));
        d51Var.setOnClickListener(new yg(zArr, kt7Var, kt7Var2, kt7Var3, kt7Var4, ks3Var, new int[1], pddVar));
        nx0 nx0Var = (nx0) obj;
        nx0Var.O = frameLayout;
        nx0Var.show();
        nx0Var.setOnDismissListener(new h5(kcVar, zArr, (byte) 4));
        nx0Var.t0(i4);
        nx0Var.K(i4);
        jj.c(d51Var, kt7Var, kt7Var2, kt7Var3, kt7Var4);
    }

    public final void D(t72 t72Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        I(xd6.M0(2131751701, null), xd6.M0(2131743564, null), "http://", true, this.d2, new fz0(this, i, selectionEnd, t72Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        trb trbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            A(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            A(new qqb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            A(new qqb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            A(new qqb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            D(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            A(new qqb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            A(new qqb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            A(new qqb(obj6, 0));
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
            int e = f59.e(getText(), i2, selectionEnd2, false);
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
                trbVar = S.getResourceProvider();
            } else {
                trbVar = null;
            }
            ?? oy0Var = new oy0(context, null, false, false, 2, trbVar);
            trb trbVar2 = trbVar;
            oy0Var.b2 = 1;
            oy0Var.c2 = new String[]{"formal", "neutral", "casual"};
            oy0Var.d2 = new String[]{"Formal", "Neutral", "Casual"};
            oy0Var.f2 = true;
            oy0Var.g2 = -1;
            ImageView imageView = new ImageView(context);
            oy0Var.S1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = xrb.G6;
            vsb.s(imageView, i4, trbVar2, PorterDuff.Mode.SRC_ATOP);
            hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.v0(i4, oy0Var.J0)), 1, -1);
            rsb K = vsb.K(0.1f, i4);
            imageView.setBackground(f0);
            vsb.j(imageView, f0, null, K, trbVar2);
            oy0Var.o1.addView(imageView, rwe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            c3f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new r7c(oy0Var, (byte) 2));
            String H0 = p7c.H0();
            oy0Var.a2 = H0;
            if (H0 == null) {
                oy0Var.a2 = y8c.i();
            }
            oy0Var.F1 = false;
            oy0Var.E1 = hl.M(12.0f);
            int i5 = xrb.a7;
            oy0Var.t0(xrb.v0(i5, oy0Var.J0));
            FrameLayout frameLayout = new FrameLayout(context);
            oy0Var.T1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, xrb.v0(i5, oy0Var.J0)), xrb.v0(i5, oy0Var.J0), xrb.v0(i5, oy0Var.J0)}));
            d51 d51Var = new d51(trbVar2, context, true);
            d51Var.setRoundRadius(24);
            oy0Var.U1 = d51Var;
            d51Var.setText(xd6.M0(2131747550, null));
            FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = oy0Var.u0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(d51Var, d);
            oy0Var.b.addView(frameLayout, rwe.e(-1, -2, 80));
            int i8 = oy0Var.u0;
            int M = hl.M(66.0f);
            ra9 ra9Var = oy0Var.n1;
            ra9Var.setPadding(i8, 0, i8, M);
            ra9Var.setClipToPadding(false);
            ra9Var.u1();
            ra9Var.setOnItemClickListener(new l0(oy0Var, trbVar2, (byte) 23));
            lc3 lc3Var = new lc3();
            lc3Var.m = false;
            lc3Var.C = false;
            lc3Var.o(v43.h);
            lc3Var.n(350L);
            ra9Var.setItemAnimator(lc3Var);
            oy0Var.e2.O(false);
            oy0Var.V1 = subSequence;
            uve.b(subSequence.toString(), new dxb(oy0Var, (byte) 2), new llb((byte) 19), false);
            oy0Var.Y1 = new gu3(this, i3, selectionEnd);
            oy0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void I(String str, String str2, String str3, boolean z, boolean z2, ku3 ku3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        trb trbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        id idVar = alertDialog$Builder2.a;
        idVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final xs0 xs0Var = new xs0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        xs0Var.setTextSize(1, 18.0f);
        xs0Var.setText(str4);
        vsb.X(xs0Var, xrb.j5, trbVar);
        xs0Var.setHintText(str2);
        vsb.l(xs0Var, 35, xrb.L6, trbVar);
        xs0Var.setSingleLine(true);
        xs0Var.setFocusable(true);
        xs0Var.setTransformHintToHeader(true);
        vsb.F(xs0Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        xs0Var.setImeOptions(6);
        xs0Var.setBackgroundDrawable(null);
        xs0Var.requestFocus();
        xs0Var.setPadding(0, 0, 0, 0);
        vsb.C(xs0Var, xrb.lg, trbVar);
        vsb.l(xs0Var, 36, xrb.mg, trbVar);
        frameLayout.addView(xs0Var, rwe.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131747154, null));
        textView.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = xrb.o6;
        int v0 = xrb.v0(i2, trbVar);
        vsb.X(textView, i2, trbVar);
        int M = hl.M(6.0f);
        int p1 = xrb.p1(0.12f, v0);
        int p12 = xrb.p1(0.15f, v0);
        hf0 i0 = xrb.i0(M, M, M, M, p1, p12, p12);
        rsb K = vsb.K(0.12f, i2);
        rsb K2 = vsb.K(0.15f, i2);
        textView.setBackground(i0);
        vsb.j(textView, i0, K, K2, trbVar);
        c3f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, rwe.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        fd7 fd7Var = new fd7(this, z, xs0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, xs0Var, fd7Var, (byte) 27));
        xs0Var.addTextChangedListener(new b7(fd7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                ed4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                xs0Var.setText(charSequence);
                xs0Var.setSelection(0, xs0Var.getText().length());
            }
        }
        fd7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(xd6.M0(2131747550, null), new x72(ku3Var, xs0Var, (byte) 28));
        alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = idVar;
            idVar.setOnDismissListener(new o1(this, (byte) 18));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    xs0 xs0Var2 = xs0Var;
                    switch (b) {
                        case 0:
                            xs0Var2.requestFocus();
                            hl.F3(xs0Var2);
                            return;
                        default:
                            xs0Var2.requestFocus();
                            hl.F3(xs0Var2);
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
                            hl.F3(xs0Var2);
                            return;
                        default:
                            xs0Var2.requestFocus();
                            hl.F3(xs0Var2);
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
            int M2 = hl.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = hl.M(36.0f);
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
            qu6.f(new qqb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            ju3 ju3Var = this.U1;
            if (ju3Var != null) {
                ju3Var.n();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        qqb[] qqbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (qqb qqbVar : (qqb[]) text.getSpans(i2, min, qqb.class)) {
                pqb pqbVar = qqbVar.b;
                int i5 = pqbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(qqbVar);
                    int spanEnd = text.getSpanEnd(qqbVar);
                    text.removeSpan(qqbVar);
                    if (spanStart < i2) {
                        text.setSpan(new qqb(new pqb(pqbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new qqb(new pqb(pqbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        pqb pqbVar2 = new pqb(pqbVar);
                        pqbVar2.a = i6;
                        text.setSpan(new qqb(pqbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            ju3 ju3Var = this.U1;
            if (ju3Var != null) {
                ju3Var.n();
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
                qqb[] qqbVarArr = (qqb[]) text.getSpans(max, min, qqb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < qqbVarArr.length; i7++) {
                            qqb qqbVar = qqbVarArr[i7];
                            int i8 = qqbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(qqbVar);
                                int spanEnd = text.getSpanEnd(qqbVarArr[i7]);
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
            int v0 = xrb.v0(xrb.Jd, this.a2);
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
            ed4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + hl.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(2131296510, xd6.M0(2131744911, null)));
            v4Var.b(new s4(2131296493, xd6.M0(2131753656, null)));
            v4Var.b(new s4(2131296499, xd6.M0(2131748833, null)));
            v4Var.b(new s4(2131296501, xd6.M0(2131748096, null)));
            v4Var.b(new s4(2131296511, xd6.M0(2131744082, null)));
            v4Var.b(new s4(2131296514, xd6.M0(2131743536, null)));
            v4Var.b(new s4(2131296500, xd6.M0(2131751701, null)));
            v4Var.b(new s4(2131296505, xd6.M0(2131746056, null)));
            v4Var.b(new s4(2131296495, xd6.M0(2131750542, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(51.0f));
            ed4.g(e, true);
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
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + hl.M(0.5f);
                } catch (Exception e3) {
                    ed4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx2.a(primaryClip.getItemAt(0).getHtmlText()));
                    bw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    hm[] hmVarArr = (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class);
                    if (hmVarArr != null) {
                        for (hm hmVar : hmVarArr) {
                            hmVar.applyFontMetrics(getPaint().getFontMetricsInt(), wl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    e59[] e59VarArr = (e59[]) getText().getSpans(max, min, e59.class);
                    if (e59VarArr != null && e59VarArr.length > 0) {
                        e59[] e59VarArr2 = (e59[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), e59.class);
                        for (int i2 = 0; i2 < e59VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(e59VarArr2[i2]);
                            spannableStringBuilder.removeSpan(e59VarArr2[i2].a);
                        }
                    } else {
                        f59.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    hl.g(getText().subSequence(max2, min2));
                    hl.X(getContext()).closeContextMenu();
                    dm4 dm4Var = this.Z0;
                    if (dm4Var != null) {
                        dm4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    hl.g(getText().subSequence(max3, min3));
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
            ed4.g(th, true);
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

    public void setDelegate(ju3 ju3Var) {
        this.U1 = ju3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new mob(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new fu3(new iu3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new fu3(new iu3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}
