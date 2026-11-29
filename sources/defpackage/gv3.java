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
public class gv3 extends EditTextBoldCursor implements nn4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public qnb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public ev3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final wqb a2;
    public int b2;
    public ie c2;
    public boolean d2;

    public gv3(Context context, wqb wqbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = wqbVar;
        int v0 = brb.v0(brb.Jd, wqbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 19));
        setClipToPadding(true);
    }

    public final void A(tpb tpbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        iu6.f(tpbVar, i, selectionEnd, getText(), this.X1);
        if (tpbVar == null) {
            Editable text = getText();
            for (ql2 ql2Var : (ql2[]) text.getSpans(i, selectionEnd, ql2.class)) {
                text.removeSpan(ql2Var);
            }
            g49[] g49VarArr = (g49[]) text.getSpans(i, selectionEnd, g49.class);
            for (int i2 = 0; i2 < g49VarArr.length; i2++) {
                text.removeSpan(g49VarArr[i2]);
                text.removeSpan(g49VarArr[i2].s);
                zl zlVar = g49VarArr[i2].w;
                if (zlVar != null) {
                    text.removeSpan(zlVar);
                }
            }
            if (g49VarArr.length > 0) {
                g(true);
            }
        }
        ev3 ev3Var = this.U1;
        if (ev3Var != null) {
            ev3Var.c();
        }
    }

    public kbc B(String str) {
        return new kbc(str, null);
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
        ft3 ft3Var = new ft3(i, selectionEnd, this);
        kd kdVar = new kd((byte) 10);
        Pattern pattern = jk.a;
        if (context == null) {
            return;
        }
        wqb wqbVar = this.a2;
        int i2 = brb.j5;
        if (wqbVar != null) {
            w0 = wqbVar.f(i2);
            w02 = wqbVar.f(brb.h5);
            wqbVar.f(brb.Aj);
            wqbVar.f(brb.Ej);
            wqbVar.f(brb.E8);
            wqbVar.f(brb.G8);
            wqbVar.f(brb.i6);
            wqbVar.f(brb.Ji);
            wqbVar.f(brb.Fi);
            wqbVar.f(brb.Hi);
        } else {
            w0 = brb.w0(null, i2, false);
            w02 = brb.w0(null, brb.h5, false);
            brb.w0(null, brb.Aj, false);
            brb.w0(null, brb.Ej, false);
            brb.w0(null, brb.E8, false);
            brb.w0(null, brb.G8, false);
            brb.w0(null, brb.i6, false);
            brb.w0(null, brb.Ji, false);
            brb.w0(null, brb.Fi, false);
            brb.w0(null, brb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ns7 ns7Var = new ns7(context, wqbVar);
        ns7Var.setTextColor(i3);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(31);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new bh((byte) 14));
        ns7 ns7Var2 = new ns7(context, wqbVar);
        ns7Var2.setTextColor(i3);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        ns7Var2.setItemCount(5);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(239);
        ns7Var2.setValue(120);
        ns7Var2.setWrapSelectorWheel(false);
        ns7Var2.setFormatter(new wh(calendar, i5, (byte) 0));
        ns7 ns7Var3 = new ns7(context, wqbVar);
        ns7Var3.setContentDescriptionCallback(new sb((byte) 1));
        ns7Var3.setWrapSelectorWheel(true);
        ns7Var3.setAllItemsCount(24);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextColor(i3);
        ns7Var3.setTextOffset(hm.L(10.0f));
        ns7Var3.setMinValue(0);
        ns7Var3.setMaxValue(23);
        ns7Var3.setFormatter(new bh((byte) 15));
        ns7 ns7Var4 = new ns7(context, wqbVar);
        ns7Var4.setContentDescriptionCallback(new sb((byte) 2));
        ns7Var4.setWrapSelectorWheel(true);
        ns7Var4.setAllItemsCount(60);
        ns7Var4.setItemCount(5);
        ns7Var4.setTextColor(i3);
        ns7Var4.setTextOffset(-hm.L(10.0f));
        ns7Var4.setMinValue(0);
        ns7Var4.setMaxValue(59);
        ns7Var4.setValue(0);
        ns7Var4.setFormatter(new bh((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ns7Var4.setValue(calendar.get(12));
        ns7Var3.setValue(calendar.get(11));
        ns7Var.setValue(calendar.get(5));
        ns7Var2.setValue(calendar.get(2) + 120);
        qnb qnbVar = new qnb(nd6.a0(null, null, 2131742382, "", "").trim(), 16.0f, null);
        qnbVar.o(hm.L(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar.a();
        qnbVar.l(1);
        qnbVar.m(i3);
        qnb qnbVar2 = new qnb(":", 18.0f, null);
        qnbVar2.o(hm.L(100.0f));
        qnbVar2.a();
        qnbVar2.l(1);
        qnbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        kj kjVar = new kj(context, ns7Var2, ns7Var, ns7Var3, ns7Var4);
        kjVar.setOrientation(1);
        frameLayout.addView(kjVar, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        kjVar.addView(frameLayout2, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131746031, null));
        textView.setTextColor(i3);
        ht2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, qnbVar2, ns7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        kjVar.addView(f7Var, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        c61 c61Var = new c61(wqbVar, context, true);
        xh xhVar = new xh(c61Var, ns7Var, ns7Var2, ns7Var3, ns7Var4);
        f7Var.addView(ns7Var, dve.l(0.2f, 0, 270));
        f7Var.addView(ns7Var2, dve.l(0.4f, 0, 270));
        f7Var.addView(ns7Var3, dve.l(0.2f, 0, 270));
        f7Var.addView(ns7Var4, dve.l(0.2f, 0, 270));
        ns7Var.setOnValueChangedListener(xhVar);
        ns7Var2.setOnValueChangedListener(xhVar);
        ns7Var3.setOnValueChangedListener(xhVar);
        ns7Var4.setOnValueChangedListener(xhVar);
        boolean[] zArr = {true};
        c61Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        c61Var.f();
        kjVar.addView(c61Var, dve.t(-1, 48, 83, 16, 15, 16, 16));
        c61Var.setOnClickListener(new yh(zArr, ns7Var, ns7Var2, ns7Var3, ns7Var4, ft3Var, new int[1], jcdVar));
        my0 my0Var = (my0) obj;
        my0Var.O = frameLayout;
        my0Var.show();
        my0Var.setOnDismissListener(new h5(kdVar, zArr, (byte) 4));
        my0Var.t0(i4);
        my0Var.K(i4);
        jk.c(c61Var, ns7Var, ns7Var2, ns7Var3, ns7Var4);
    }

    public final void D(p82 p82Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        I(nd6.M0(2131751677, null), nd6.M0(2131743540, null), "http://", true, this.d2, new e01(this, i, selectionEnd, p82Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        wqb wqbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            A(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            A(new tpb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            A(new tpb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            A(new tpb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            D(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            A(new tpb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            A(new tpb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            A(new tpb(obj6, 0));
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
            int e = g49.e(getText(), i2, selectionEnd2, false);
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
                wqbVar = S.getResourceProvider();
            } else {
                wqbVar = null;
            }
            ?? nz0Var = new nz0(context, null, false, false, 2, wqbVar);
            wqb wqbVar2 = wqbVar;
            nz0Var.b2 = 1;
            nz0Var.c2 = new String[]{"formal", "neutral", "casual"};
            nz0Var.d2 = new String[]{"Formal", "Neutral", "Casual"};
            nz0Var.f2 = true;
            nz0Var.g2 = -1;
            ImageView imageView = new ImageView(context);
            nz0Var.S1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231273);
            int i4 = brb.G6;
            asb.s(imageView, i4, wqbVar2, PorterDuff.Mode.SRC_ATOP);
            hg0 f0 = brb.f0(brb.p1(0.1f, brb.v0(i4, nz0Var.J0)), 1, -1);
            wrb K = asb.K(0.1f, i4);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, K, wqbVar2);
            nz0Var.o1.addView(imageView, dve.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            s1f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new u6c(nz0Var, (byte) 2));
            String H0 = s6c.H0();
            nz0Var.a2 = H0;
            if (H0 == null) {
                nz0Var.a2 = b8c.i();
            }
            nz0Var.F1 = false;
            nz0Var.E1 = hm.L(12.0f);
            int i5 = brb.a7;
            nz0Var.t0(brb.v0(i5, nz0Var.J0));
            FrameLayout frameLayout = new FrameLayout(context);
            nz0Var.T1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, brb.v0(i5, nz0Var.J0)), brb.v0(i5, nz0Var.J0), brb.v0(i5, nz0Var.J0)}));
            c61 c61Var = new c61(wqbVar2, context, true);
            c61Var.setRoundRadius(24);
            nz0Var.U1 = c61Var;
            c61Var.setText(nd6.M0(2131747526, null));
            FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = nz0Var.u0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(c61Var, d);
            nz0Var.b.addView(frameLayout, dve.e(-1, -2, 80));
            int i8 = nz0Var.u0;
            int L = hm.L(66.0f);
            u99 u99Var = nz0Var.n1;
            u99Var.setPadding(i8, 0, i8, L);
            u99Var.setClipToPadding(false);
            u99Var.t1();
            u99Var.setOnItemClickListener(new l0(nz0Var, wqbVar2, (byte) 23));
            hd3 hd3Var = new hd3();
            hd3Var.m = false;
            hd3Var.C = false;
            hd3Var.o(r53.h);
            hd3Var.n(350L);
            u99Var.setItemAnimator(hd3Var);
            nz0Var.e2.O(false);
            nz0Var.V1 = subSequence;
            jue.b(subSequence.toString(), new lrb(nz0Var, (byte) 5), new okb((byte) 17), false);
            nz0Var.Y1 = new bv3(this, i3, selectionEnd);
            nz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void I(String str, String str2, String str3, boolean z, boolean z2, fv3 fv3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        wqb wqbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        ie ieVar = alertDialog$Builder2.a;
        ieVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final wc wcVar = new wc(getContext(), (byte) 4);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        wcVar.setTextSize(1, 18.0f);
        wcVar.setText(str4);
        asb.X(wcVar, brb.j5, wqbVar);
        wcVar.setHintText(str2);
        asb.l(wcVar, 35, brb.L6, wqbVar);
        wcVar.setSingleLine(true);
        wcVar.setFocusable(true);
        wcVar.setTransformHintToHeader(true);
        asb.F(wcVar, brb.k6, brb.l6, brb.p7, wqbVar);
        wcVar.setImeOptions(6);
        wcVar.setBackgroundDrawable(null);
        wcVar.requestFocus();
        wcVar.setPadding(0, 0, 0, 0);
        asb.C(wcVar, brb.lg, wqbVar);
        asb.l(wcVar, 36, brb.mg, wqbVar);
        frameLayout.addView(wcVar, dve.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131747130, null));
        textView.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView.setGravity(17);
        int i2 = brb.o6;
        int v0 = brb.v0(i2, wqbVar);
        asb.X(textView, i2, wqbVar);
        int L = hm.L(6.0f);
        int p1 = brb.p1(0.12f, v0);
        int p12 = brb.p1(0.15f, v0);
        hg0 i0 = brb.i0(L, L, L, L, p1, p12, p12);
        wrb K = asb.K(0.12f, i2);
        wrb K2 = asb.K(0.15f, i2);
        textView.setBackground(i0);
        asb.j(textView, i0, K, K2, wqbVar);
        s1f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, dve.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        zc7 zc7Var = new zc7(this, z, wcVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, wcVar, zc7Var, (byte) 27));
        wcVar.addTextChangedListener(new b7(zc7Var, (byte) 20));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                fd4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                wcVar.setText(charSequence);
                wcVar.setSelection(0, wcVar.getText().length());
            }
        }
        zc7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(nd6.M0(2131747526, null), new t82(fv3Var, wcVar, (byte) 28));
        alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
        if (z2) {
            this.c2 = ieVar;
            ieVar.setOnDismissListener(new o1(this, (byte) 18));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    wc wcVar2 = wcVar;
                    switch (b) {
                        case 0:
                            wcVar2.requestFocus();
                            hm.E3(wcVar2);
                            return;
                        default:
                            wcVar2.requestFocus();
                            hm.E3(wcVar2);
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
                    wc wcVar2 = wcVar;
                    switch (b) {
                        case 0:
                            wcVar2.requestFocus();
                            hm.E3(wcVar2);
                            return;
                        default:
                            wcVar2.requestFocus();
                            hm.E3(wcVar2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wcVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int L2 = hm.L(24.0f);
            marginLayoutParams.leftMargin = L2;
            marginLayoutParams.rightMargin = L2;
            marginLayoutParams.height = hm.L(36.0f);
            wcVar.setLayoutParams(marginLayoutParams);
        }
        wcVar.setSelection(0, wcVar.getText().length());
    }

    @Override
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            iu6.f(new tpb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.c();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        tpb[] tpbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (tpb tpbVar : (tpb[]) text.getSpans(i2, min, tpb.class)) {
                spb spbVar = tpbVar.b;
                int i5 = spbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(tpbVar);
                    int spanEnd = text.getSpanEnd(tpbVar);
                    text.removeSpan(tpbVar);
                    if (spanStart < i2) {
                        text.setSpan(new tpb(new spb(spbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new tpb(new spb(spbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        spb spbVar2 = new spb(spbVar);
                        spbVar2.a = i6;
                        text.setSpan(new tpb(spbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.c();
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
                tpb[] tpbVarArr = (tpb[]) text.getSpans(max, min, tpb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < tpbVarArr.length; i7++) {
                            tpb tpbVar = tpbVarArr[i7];
                            int i8 = tpbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(tpbVar);
                                int spanEnd = text.getSpanEnd(tpbVarArr[i7]);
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
            int v0 = brb.v0(brb.Jd, this.a2);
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
            fd4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + hm.L(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(2131296510, nd6.M0(2131744887, null)));
            v4Var.b(new s4(2131296493, nd6.M0(2131753632, null)));
            v4Var.b(new s4(2131296499, nd6.M0(2131748809, null)));
            v4Var.b(new s4(2131296501, nd6.M0(2131748072, null)));
            v4Var.b(new s4(2131296511, nd6.M0(2131744058, null)));
            v4Var.b(new s4(2131296514, nd6.M0(2131743512, null)));
            v4Var.b(new s4(2131296500, nd6.M0(2131751677, null)));
            v4Var.b(new s4(2131296505, nd6.M0(2131746032, null)));
            v4Var.b(new s4(2131296495, nd6.M0(2131750518, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(51.0f));
            fd4.g(e, true);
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
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + hm.L(0.5f);
                } catch (Exception e3) {
                    fd4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ny2.a(primaryClip.getItemAt(0).getHtmlText()));
                    uw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class);
                    if (hnVarArr != null) {
                        for (hn hnVar : hnVarArr) {
                            hnVar.applyFontMetrics(getPaint().getFontMetricsInt(), wm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    f49[] f49VarArr = (f49[]) getText().getSpans(max, min, f49.class);
                    if (f49VarArr != null && f49VarArr.length > 0) {
                        f49[] f49VarArr2 = (f49[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), f49.class);
                        for (int i2 = 0; i2 < f49VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(f49VarArr2[i2]);
                            spannableStringBuilder.removeSpan(f49VarArr2[i2].a);
                        }
                    } else {
                        g49.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    hm.g(getText().subSequence(max2, min2));
                    hm.W(getContext()).closeContextMenu();
                    gm4 gm4Var = this.Z0;
                    if (gm4Var != null) {
                        gm4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    hm.g(getText().subSequence(max3, min3));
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
            fd4.g(th, true);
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

    public void setDelegate(ev3 ev3Var) {
        this.U1 = ev3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new qnb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new av3(new dv3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new av3(new dv3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}
