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
public class ox3 extends EditTextBoldCursor implements dr4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public mie S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public mx3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final ule d2;
    public int e2;
    public ze f2;
    public boolean g2;

    public ox3(Context context, ule uleVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = uleVar;
        int u0 = yle.u0(yle.Dd, uleVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new u(this, (byte) 22));
        setClipToPadding(true);
    }

    public final void B(pke pkeVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        zz6.f(pkeVar, i, selectionEnd, getText(), this.a2);
        if (pkeVar == null) {
            Editable text = getText();
            for (dm2 dm2Var : (dm2[]) text.getSpans(i, selectionEnd, dm2.class)) {
                text.removeSpan(dm2Var);
            }
            yb9[] yb9VarArr = (yb9[]) text.getSpans(i, selectionEnd, yb9.class);
            for (int i2 = 0; i2 < yb9VarArr.length; i2++) {
                text.removeSpan(yb9VarArr[i2]);
                text.removeSpan(yb9VarArr[i2].s);
                fm fmVar = yb9VarArr[i2].w;
                if (fmVar != null) {
                    text.removeSpan(fmVar);
                }
            }
            if (yb9VarArr.length > 0) {
                g(true);
            }
        }
        mx3 mx3Var = this.X1;
        if (mx3Var != null) {
            mx3Var.l();
        }
    }

    public b7f C(String str) {
        return new b7f(str, null);
    }

    public final void D() {
        int selectionEnd;
        int v0;
        int v02;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        Context context = getContext();
        mv3 mv3Var = new mv3(i, selectionEnd, this);
        sd sdVar = new sd((byte) 10);
        Pattern pattern = qk.a;
        if (context == null) {
            return;
        }
        ule uleVar = this.d2;
        int i2 = yle.d5;
        if (uleVar != null) {
            v0 = uleVar.f(i2);
            v02 = uleVar.f(yle.b5);
            uleVar.f(yle.sj);
            uleVar.f(yle.wj);
            uleVar.f(yle.y8);
            uleVar.f(yle.A8);
            uleVar.f(yle.c6);
            uleVar.f(yle.Bi);
            uleVar.f(yle.xi);
            uleVar.f(yle.zi);
        } else {
            v0 = yle.v0(null, i2, false);
            v02 = yle.v0(null, yle.b5, false);
            yle.v0(null, yle.sj, false);
            yle.v0(null, yle.wj, false);
            yle.v0(null, yle.y8, false);
            yle.v0(null, yle.A8, false);
            yle.v0(null, yle.c6, false);
            yle.v0(null, yle.Bi, false);
            yle.v0(null, yle.xi, false);
            yle.v0(null, yle.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        c08 c08Var = new c08(context, uleVar);
        c08Var.setTextColor(i3);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        c08Var.setMinValue(1);
        c08Var.setMaxValue(31);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new sh((byte) 15));
        c08 c08Var2 = new c08(context, uleVar);
        c08Var2.setTextColor(i3);
        c08Var2.setTextOffset(-nm.M(10.0f));
        c08Var2.setItemCount(5);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(239);
        c08Var2.setValue(120);
        c08Var2.setWrapSelectorWheel(false);
        c08Var2.setFormatter(new oi(calendar, i5, (byte) 0));
        c08 c08Var3 = new c08(context, uleVar);
        c08Var3.setContentDescriptionCallback(new tb((byte) 1));
        c08Var3.setWrapSelectorWheel(true);
        c08Var3.setAllItemsCount(24);
        c08Var3.setItemCount(5);
        c08Var3.setTextColor(i3);
        c08Var3.setTextOffset(nm.M(10.0f));
        c08Var3.setMinValue(0);
        c08Var3.setMaxValue(23);
        c08Var3.setFormatter(new sh((byte) 16));
        c08 c08Var4 = new c08(context, uleVar);
        c08Var4.setContentDescriptionCallback(new tb((byte) 2));
        c08Var4.setWrapSelectorWheel(true);
        c08Var4.setAllItemsCount(60);
        c08Var4.setItemCount(5);
        c08Var4.setTextColor(i3);
        c08Var4.setTextOffset(-nm.M(10.0f));
        c08Var4.setMinValue(0);
        c08Var4.setMaxValue(59);
        c08Var4.setValue(0);
        c08Var4.setFormatter(new sh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        c08Var4.setValue(calendar.get(12));
        c08Var3.setValue(calendar.get(11));
        c08Var.setValue(calendar.get(5));
        c08Var2.setValue(calendar.get(2) + 120);
        mie mieVar = new mie(fj6.a0(null, null, 2131742094, "", "").trim(), 16.0f, null);
        mieVar.o(nm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mieVar.a();
        mieVar.l(1);
        mieVar.m(i3);
        mie mieVar2 = new mie(":", 18.0f, null);
        mieVar2.o(nm.M(100.0f));
        mieVar2.a();
        mieVar2.l(1);
        mieVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        uj ujVar = new uj(context, c08Var2, c08Var, c08Var3, c08Var4);
        ujVar.setOrientation(1);
        frameLayout.addView(ujVar, euh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ujVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131745867, null));
        textView.setTextColor(i3);
        eu2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 11));
        f7 f7Var = new f7(context, mieVar2, c08Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        ujVar.addView(f7Var, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        w61 w61Var = new w61(uleVar, context, true);
        qi qiVar = new qi(w61Var, c08Var, c08Var2, c08Var3, c08Var4);
        f7Var.addView(c08Var, euh.l(0.2f, 0, 270));
        f7Var.addView(c08Var2, euh.l(0.4f, 0, 270));
        f7Var.addView(c08Var3, euh.l(0.2f, 0, 270));
        f7Var.addView(c08Var4, euh.l(0.2f, 0, 270));
        c08Var.setOnValueChangedListener(qiVar);
        c08Var2.setOnValueChangedListener(qiVar);
        c08Var3.setOnValueChangedListener(qiVar);
        c08Var4.setOnValueChangedListener(qiVar);
        boolean[] zArr = {true};
        w61Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        w61Var.f();
        ujVar.addView(w61Var, euh.t(-1, 48, 83, 16, 15, 16, 16));
        w61Var.setOnClickListener(new ri(zArr, c08Var, c08Var2, c08Var3, c08Var4, mv3Var, new int[1], j75Var));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = frameLayout;
        dz0Var.show();
        dz0Var.setOnDismissListener(new h5(sdVar, zArr, (byte) 4));
        dz0Var.p0(i4);
        dz0Var.E(i4);
        qk.c(w61Var, c08Var, c08Var2, c08Var3, c08Var4);
    }

    public final void E(c92 c92Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(fj6.M0(2131751667, null), fj6.M0(2131743332, null), "http://", true, this.g2, new w01(this, i, selectionEnd, c92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        ule uleVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new pke(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new pke(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new pke(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new pke(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new pke(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new pke(obj6, 0));
            h();
            return true;
        } else if (i == 2131296504) {
            int i2 = this.Y1;
            if (i2 >= 0 && (selectionEnd2 = this.Z1) >= 0) {
                this.Z1 = -1;
                this.Y1 = -1;
            } else {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            }
            int e = yb9.e(getText(), i2, selectionEnd2, false);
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
            D();
            return true;
        } else if (i != 2131296513) {
            return false;
        } else {
            int i3 = this.Y1;
            if (i3 >= 0 && (selectionEnd = this.Z1) >= 0) {
                this.Z1 = -1;
                this.Y1 = -1;
            } else {
                i3 = getSelectionStart();
                selectionEnd = getSelectionEnd();
            }
            CharSequence subSequence = getText().subSequence(i3, selectionEnd);
            e T = LaunchActivity.T();
            Context context = getContext();
            if (T != null) {
                uleVar = T.getResourceProvider();
            } else {
                uleVar = null;
            }
            ?? d01Var = new d01(context, null, false, false, 2, uleVar);
            ule uleVar2 = uleVar;
            d01Var.a2 = 1;
            d01Var.b2 = new String[]{"formal", "neutral", "casual"};
            d01Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            d01Var.e2 = true;
            d01Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            d01Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231278);
            int i4 = yle.A6;
            ane.s(imageView, i4, uleVar2, PorterDuff.Mode.SRC_ATOP);
            qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i4, d01Var.K0)), 1, -1);
            wme K = ane.K(0.1f, i4);
            imageView.setBackground(d0);
            ane.j(imageView, d0, null, K, uleVar2);
            d01Var.n1.addView(imageView, euh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            u0i.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new j2f(d01Var, (byte) 2));
            String E0 = h2f.E0();
            d01Var.Z1 = E0;
            if (E0 == null) {
                d01Var.Z1 = x3f.l();
            }
            d01Var.E1 = false;
            d01Var.D1 = nm.M(12.0f);
            int i5 = yle.U6;
            d01Var.p0(yle.u0(i5, d01Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            d01Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i5, d01Var.K0)), yle.u0(i5, d01Var.K0), yle.u0(i5, d01Var.K0)}));
            w61 w61Var = new w61(uleVar2, context, true);
            w61Var.setRoundRadius(24);
            d01Var.T1 = w61Var;
            w61Var.setText(fj6.M0(2131747363, null));
            FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = d01Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(w61Var, d);
            d01Var.b.addView(frameLayout, euh.e(-1, -2, 80));
            int i8 = d01Var.v0;
            int M = nm.M(66.0f);
            ch9 ch9Var = d01Var.m1;
            ch9Var.setPadding(i8, 0, i8, M);
            ch9Var.setClipToPadding(false);
            ch9Var.z1();
            ch9Var.setOnItemClickListener(new k0(d01Var, uleVar2, (byte) 23));
            re3 re3Var = new re3();
            re3Var.m = false;
            re3Var.C = false;
            re3Var.o(i63.h);
            re3Var.n(350L);
            ch9Var.setItemAnimator(re3Var);
            d01Var.d2.O(false);
            d01Var.U1 = subSequence;
            Pattern pattern = e66.a;
            e66.b(subSequence.toString(), new tlb((Object) d01Var, (byte) 16), new cze((byte) 4), false);
            d01Var.X1 = new ix3(this, i3, selectionEnd);
            d01Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, nx3 nx3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        ule uleVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        ze zeVar = alertDialog$Builder2.a;
        zeVar.V = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final wc wcVar = new wc(getContext(), (byte) 4);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        wcVar.setTextSize(1, 18.0f);
        wcVar.setText(str4);
        ane.X(wcVar, yle.d5, uleVar);
        wcVar.setHintText(str2);
        ane.l(wcVar, 35, yle.F6, uleVar);
        wcVar.setSingleLine(true);
        wcVar.setFocusable(true);
        wcVar.setTransformHintToHeader(true);
        ane.F(wcVar, yle.e6, yle.f6, yle.j7, uleVar);
        wcVar.setImeOptions(6);
        wcVar.setBackgroundDrawable(null);
        wcVar.requestFocus();
        wcVar.setPadding(0, 0, 0, 0);
        ane.C(wcVar, yle.fg, uleVar);
        ane.l(wcVar, 36, yle.gg, uleVar);
        frameLayout.addView(wcVar, euh.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131746967, null));
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = yle.i6;
        int u0 = yle.u0(i2, uleVar);
        ane.X(textView, i2, uleVar);
        int M = nm.M(6.0f);
        int q1 = yle.q1(0.12f, u0);
        int q12 = yle.q1(0.15f, u0);
        qw9 h0 = yle.h0(M, M, M, M, q1, q12, q12);
        wme K = ane.K(0.12f, i2);
        wme K2 = ane.K(0.15f, i2);
        textView.setBackground(h0);
        ane.j(textView, h0, K, K2, uleVar);
        u0i.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, euh.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        li7 li7Var = new li7(this, z, wcVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, wcVar, li7Var, (byte) 27));
        wcVar.addTextChangedListener(new u(li7Var, (byte) 23));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                ug4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                wcVar.setText(charSequence);
                wcVar.setSelection(0, wcVar.getText().length());
            }
        }
        li7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(fj6.M0(2131747363, null), new jx3(nx3Var, wcVar, (byte) 0));
        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = zeVar;
            zeVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    wc wcVar2 = wcVar;
                    switch (b) {
                        case 0:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            return;
                        default:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            return;
                    }
                }
            });
            this.f2.r(250L);
        } else {
            alertDialog$Builder2.o().setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    wc wcVar2 = wcVar;
                    switch (b) {
                        case 0:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            return;
                        default:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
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
            int M2 = nm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = nm.M(36.0f);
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
            zz6.f(new pke(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            mx3 mx3Var = this.X1;
            if (mx3Var != null) {
                mx3Var.l();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        pke[] pkeVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (pke pkeVar : (pke[]) text.getSpans(i2, min, pke.class)) {
                oke okeVar = pkeVar.b;
                int i5 = okeVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(pkeVar);
                    int spanEnd = text.getSpanEnd(pkeVar);
                    text.removeSpan(pkeVar);
                    if (spanStart < i2) {
                        text.setSpan(new pke(new oke(okeVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new pke(new oke(okeVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        oke okeVar2 = new oke(okeVar);
                        okeVar2.a = i6;
                        text.setSpan(new pke(okeVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            mx3 mx3Var = this.X1;
            if (mx3Var != null) {
                mx3Var.l();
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
                pke[] pkeVarArr = (pke[]) text.getSpans(max, min, pke.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < pkeVarArr.length; i7++) {
                            pke pkeVar = pkeVarArr[i7];
                            int i8 = pkeVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(pkeVar);
                                int spanEnd = text.getSpanEnd(pkeVarArr[i7]);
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
        return this.a2;
    }

    public String getCaption() {
        return this.Q1;
    }

    @Override
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = yle.u0(yle.Dd, this.d2);
            this.e2 = u0;
            this.H = u0;
        }
        canvas.save();
        canvas.translate(0.0f, this.S);
        super.onDraw(canvas);
        try {
            if (this.R1 != null && this.T1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.W1);
                canvas.save();
                canvas.translate(this.U1, this.V1);
                this.R1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (this.S1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + nm.M(1.0f), 1.0f, this.W1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.Q1)) {
            v4Var.l(this.Q1);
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
            v4Var.b(new s4(2131296510, fj6.M0(2131744682, null)));
            v4Var.b(new s4(2131296493, fj6.M0(2131753626, null)));
            v4Var.b(new s4(2131296499, fj6.M0(2131748729, null)));
            v4Var.b(new s4(2131296501, fj6.M0(2131747951, null)));
            v4Var.b(new s4(2131296511, fj6.M0(2131743852, null)));
            v4Var.b(new s4(2131296514, fj6.M0(2131743304, null)));
            v4Var.b(new s4(2131296500, fj6.M0(2131751667, null)));
            v4Var.b(new s4(2131296505, fj6.M0(2131745868, null)));
            v4Var.b(new s4(2131296495, fj6.M0(2131750508, null)));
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
            this.c2 = z;
            super.onMeasure(i, i2);
            if (this.c2) {
                this.b2 = getLineCount();
            }
            this.c2 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(51.0f));
            ug4.g(e, true);
        }
        this.R1 = null;
        String str = this.Q1;
        if (str != null && str.length() > 0) {
            Editable text = getText();
            if (text.length() > 1 && text.charAt(0) == '@' && (indexOf = TextUtils.indexOf((CharSequence) text, ' ')) != -1) {
                TextPaint paint = getPaint();
                CharSequence subSequence = text.subSequence(0, indexOf + 1);
                int ceil = (int) Math.ceil(paint.measureText(text, 0, i3));
                this.T1 = subSequence.length();
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ceil;
                CharSequence ellipsize = TextUtils.ellipsize(this.Q1, paint, measuredWidth, TextUtils.TruncateAt.END);
                this.U1 = ceil;
                try {
                    StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.R1 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        this.U1 = (int) (this.U1 + (-this.R1.getLineLeft(0)));
                    }
                    this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + nm.M(0.5f);
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ez2.a(primaryClip.getItemAt(0).getHtmlText()));
                    oz3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                    if (nnVarArr != null) {
                        for (nn nnVar : nnVarArr) {
                            nnVar.applyFontMetrics(getPaint().getFontMetricsInt(), cn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    xb9[] xb9VarArr = (xb9[]) getText().getSpans(max, min, xb9.class);
                    if (xb9VarArr != null && xb9VarArr.length > 0) {
                        xb9[] xb9VarArr2 = (xb9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xb9.class);
                        for (int i2 = 0; i2 < xb9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(xb9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(xb9VarArr2[i2].a);
                        }
                    } else {
                        yb9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    nm.g(getText().subSequence(max2, min2));
                    nm.X(getContext()).closeContextMenu();
                    up4 up4Var = this.c1;
                    if (up4Var != null) {
                        up4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    nm.g(getText().subSequence(max3, min3));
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
            ug4.g(th, true);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!I(i) && !super.performAccessibilityAction(i, bundle)) {
            return false;
        }
        return true;
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.a2 = z;
    }

    public void setCaption(String str) {
        String str2 = this.Q1;
        if ((str2 != null && str2.length() != 0) || (str != null && str.length() != 0)) {
            String str3 = this.Q1;
            if (str3 == null || !str3.equals(str)) {
                this.Q1 = str;
                if (str != null) {
                    this.Q1 = str.replace('\n', ' ');
                }
                requestLayout();
            }
        }
    }

    public void setDelegate(mx3 mx3Var) {
        this.X1 = mx3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new mie(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new hx3(new lx3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new hx3(new lx3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
