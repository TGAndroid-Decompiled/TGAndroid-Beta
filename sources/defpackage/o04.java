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
public class o04 extends EditTextBoldCursor implements av4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public eod S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public m04 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final krd d2;
    public int e2;
    public df f2;
    public boolean g2;

    public o04(Context context, krd krdVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = krdVar;
        int u0 = ord.u0(ord.Dd, krdVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(hqd hqdVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        q57.f(hqdVar, i, selectionEnd, getText(), this.a2);
        if (hqdVar == null) {
            Editable text = getText();
            for (ro2 ro2Var : (ro2[]) text.getSpans(i, selectionEnd, ro2.class)) {
                text.removeSpan(ro2Var);
            }
            gj9[] gj9VarArr = (gj9[]) text.getSpans(i, selectionEnd, gj9.class);
            for (int i2 = 0; i2 < gj9VarArr.length; i2++) {
                text.removeSpan(gj9VarArr[i2]);
                text.removeSpan(gj9VarArr[i2].s);
                sm smVar = gj9VarArr[i2].w;
                if (smVar != null) {
                    text.removeSpan(smVar);
                }
            }
            if (gj9VarArr.length > 0) {
                g(true);
            }
        }
        m04 m04Var = this.X1;
        if (m04Var != null) {
            m04Var.h();
        }
    }

    public rce C(String str) {
        return new rce(str, null);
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
        my3 my3Var = new my3(i, selectionEnd, this);
        wd wdVar = new wd((byte) 10);
        Pattern pattern = dl.a;
        if (context == null) {
            return;
        }
        krd krdVar = this.d2;
        int i2 = ord.d5;
        if (krdVar != null) {
            v0 = krdVar.f(i2);
            v02 = krdVar.f(ord.b5);
            krdVar.f(ord.sj);
            krdVar.f(ord.wj);
            krdVar.f(ord.y8);
            krdVar.f(ord.A8);
            krdVar.f(ord.c6);
            krdVar.f(ord.Bi);
            krdVar.f(ord.xi);
            krdVar.f(ord.zi);
        } else {
            v0 = ord.v0(null, i2, false);
            v02 = ord.v0(null, ord.b5, false);
            ord.v0(null, ord.sj, false);
            ord.v0(null, ord.wj, false);
            ord.v0(null, ord.y8, false);
            ord.v0(null, ord.A8, false);
            ord.v0(null, ord.c6, false);
            ord.v0(null, ord.Bi, false);
            ord.v0(null, ord.xi, false);
            ord.v0(null, ord.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        c68 c68Var = new c68(context, krdVar);
        c68Var.setTextColor(i3);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        c68Var.setMinValue(1);
        c68Var.setMaxValue(31);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new vh((byte) 15));
        c68 c68Var2 = new c68(context, krdVar);
        c68Var2.setTextColor(i3);
        c68Var2.setTextOffset(-an.M(10.0f));
        c68Var2.setItemCount(5);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(239);
        c68Var2.setValue(120);
        c68Var2.setWrapSelectorWheel(false);
        c68Var2.setFormatter(new qi(calendar, i5, (byte) 0));
        c68 c68Var3 = new c68(context, krdVar);
        c68Var3.setContentDescriptionCallback(new vb((byte) 1));
        c68Var3.setWrapSelectorWheel(true);
        c68Var3.setAllItemsCount(24);
        c68Var3.setItemCount(5);
        c68Var3.setTextColor(i3);
        c68Var3.setTextOffset(an.M(10.0f));
        c68Var3.setMinValue(0);
        c68Var3.setMaxValue(23);
        c68Var3.setFormatter(new vh((byte) 16));
        c68 c68Var4 = new c68(context, krdVar);
        c68Var4.setContentDescriptionCallback(new vb((byte) 2));
        c68Var4.setWrapSelectorWheel(true);
        c68Var4.setAllItemsCount(60);
        c68Var4.setItemCount(5);
        c68Var4.setTextColor(i3);
        c68Var4.setTextOffset(-an.M(10.0f));
        c68Var4.setMinValue(0);
        c68Var4.setMaxValue(59);
        c68Var4.setValue(0);
        c68Var4.setFormatter(new vh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        c68Var4.setValue(calendar.get(12));
        c68Var3.setValue(calendar.get(11));
        c68Var.setValue(calendar.get(5));
        c68Var2.setValue(calendar.get(2) + 120);
        eod eodVar = new eod(qo6.a0(null, null, 2131742129, "", "").trim(), 16.0f, null);
        eodVar.o(an.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        eodVar.l(1);
        eodVar.m(i3);
        eod eodVar2 = new eod(":", 18.0f, null);
        eodVar2.o(an.M(100.0f));
        eodVar2.a();
        eodVar2.l(1);
        eodVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ek ekVar = new ek(context, c68Var2, c68Var, c68Var3, c68Var4);
        ekVar.setOrientation(1);
        frameLayout.addView(ekVar, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ekVar.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131745900, null));
        textView.setTextColor(i3);
        sw2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, eodVar2, c68Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ekVar.addView(h7Var, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        z71 z71Var = new z71(krdVar, context, true);
        ri riVar = new ri(z71Var, c68Var, c68Var2, c68Var3, c68Var4);
        h7Var.addView(c68Var, tzg.l(0.2f, 0, 270));
        h7Var.addView(c68Var2, tzg.l(0.4f, 0, 270));
        h7Var.addView(c68Var3, tzg.l(0.2f, 0, 270));
        h7Var.addView(c68Var4, tzg.l(0.2f, 0, 270));
        c68Var.setOnValueChangedListener(riVar);
        c68Var2.setOnValueChangedListener(riVar);
        c68Var3.setOnValueChangedListener(riVar);
        c68Var4.setOnValueChangedListener(riVar);
        boolean[] zArr = {true};
        z71Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        z71Var.f();
        ekVar.addView(z71Var, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        z71Var.setOnClickListener(new si(zArr, c68Var, c68Var2, c68Var3, c68Var4, my3Var, new int[1], mgfVar));
        d01 d01Var = (d01) obj;
        d01Var.Q = frameLayout;
        d01Var.show();
        d01Var.setOnDismissListener(new h5(wdVar, zArr, (byte) 4));
        d01Var.p0(i4);
        d01Var.E(i4);
        dl.c(z71Var, c68Var, c68Var2, c68Var3, c68Var4);
    }

    public final void E(bb2 bb2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(qo6.M0(2131751667, null), qo6.M0(2131743366, null), "http://", true, this.g2, new x11(this, i, selectionEnd, bb2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        krd krdVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new hqd(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new hqd(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new hqd(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new hqd(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new hqd(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new hqd(obj6, 0));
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
            int e = gj9.e(getText(), i2, selectionEnd2, false);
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
                krdVar = T.getResourceProvider();
            } else {
                krdVar = null;
            }
            ?? e11Var = new e11(context, null, false, false, 2, krdVar);
            krd krdVar2 = krdVar;
            e11Var.a2 = 1;
            e11Var.b2 = new String[]{"formal", "neutral", "casual"};
            e11Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            e11Var.e2 = true;
            e11Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            e11Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231278);
            int i4 = ord.A6;
            qsd.s(imageView, i4, krdVar2, PorterDuff.Mode.SRC_ATOP);
            e4a d0 = ord.d0(ord.q1(0.1f, ord.u0(i4, e11Var.K0)), 1, -1);
            msd K = qsd.K(0.1f, i4);
            imageView.setBackground(d0);
            qsd.j(imageView, d0, null, K, krdVar2);
            e11Var.n1.addView(imageView, tzg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            m6h.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new c8e(e11Var, (byte) 2));
            String D0 = a8e.D0();
            e11Var.Z1 = D0;
            if (D0 == null) {
                e11Var.Z1 = l9e.j();
            }
            e11Var.E1 = false;
            e11Var.D1 = an.M(12.0f);
            int i5 = ord.U6;
            e11Var.p0(ord.u0(i5, e11Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            e11Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, ord.u0(i5, e11Var.K0)), ord.u0(i5, e11Var.K0), ord.u0(i5, e11Var.K0)}));
            z71 z71Var = new z71(krdVar2, context, true);
            z71Var.setRoundRadius(24);
            e11Var.T1 = z71Var;
            z71Var.setText(qo6.M0(2131747396, null));
            FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = e11Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(z71Var, d);
            e11Var.b.addView(frameLayout, tzg.e(-1, -2, 80));
            int i8 = e11Var.v0;
            int M = an.M(66.0f);
            oo9 oo9Var = e11Var.m1;
            oo9Var.setPadding(i8, 0, i8, M);
            oo9Var.setClipToPadding(false);
            oo9Var.z1();
            oo9Var.setOnItemClickListener(new k0(e11Var, krdVar2, (byte) 23));
            lh3 lh3Var = new lh3();
            lh3Var.m = false;
            lh3Var.C = false;
            lh3Var.o(d93.h);
            lh3Var.n(350L);
            oo9Var.setItemAnimator(lh3Var);
            e11Var.d2.O(false);
            e11Var.U1 = subSequence;
            nzg.b(subSequence.toString(), new ryb((Object) e11Var, (byte) 14), new zwd((byte) 6), false);
            e11Var.X1 = new i04(this, i3, selectionEnd);
            e11Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, n04 n04Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        krd krdVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        df dfVar = alertDialog$Builder2.a;
        dfVar.V = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final ad adVar = new ad(getContext(), (byte) 4);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        adVar.setTextSize(1, 18.0f);
        adVar.setText(str4);
        qsd.X(adVar, ord.d5, krdVar);
        adVar.setHintText(str2);
        qsd.l(adVar, 35, ord.F6, krdVar);
        adVar.setSingleLine(true);
        adVar.setFocusable(true);
        adVar.setTransformHintToHeader(true);
        qsd.F(adVar, ord.e6, ord.f6, ord.j7, krdVar);
        adVar.setImeOptions(6);
        adVar.setBackgroundDrawable(null);
        adVar.requestFocus();
        adVar.setPadding(0, 0, 0, 0);
        qsd.C(adVar, ord.fg, krdVar);
        qsd.l(adVar, 36, ord.gg, krdVar);
        frameLayout.addView(adVar, tzg.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131747000, null));
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = ord.i6;
        int u0 = ord.u0(i2, krdVar);
        qsd.X(textView, i2, krdVar);
        int M = an.M(6.0f);
        int q1 = ord.q1(0.12f, u0);
        int q12 = ord.q1(0.15f, u0);
        e4a h0 = ord.h0(M, M, M, M, q1, q12, q12);
        msd K = qsd.K(0.12f, i2);
        msd K2 = qsd.K(0.15f, i2);
        textView.setBackground(h0);
        qsd.j(textView, h0, K, K2, krdVar);
        m6h.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, tzg.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        io7 io7Var = new io7(this, z, adVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, adVar, io7Var, (byte) 27));
        adVar.addTextChangedListener(new d7(io7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                mk4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                adVar.setText(charSequence);
                adVar.setSelection(0, adVar.getText().length());
            }
        }
        io7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(qo6.M0(2131747396, null), new j04(n04Var, adVar, (byte) 0));
        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = dfVar;
            dfVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ad adVar2 = adVar;
                    switch (b) {
                        case 0:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            return;
                        default:
                            adVar2.requestFocus();
                            an.J3(adVar2);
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
                    ad adVar2 = adVar;
                    switch (b) {
                        case 0:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            return;
                        default:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) adVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = an.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = an.M(36.0f);
            adVar.setLayoutParams(marginLayoutParams);
        }
        adVar.setSelection(0, adVar.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            q57.f(new hqd(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            m04 m04Var = this.X1;
            if (m04Var != null) {
                m04Var.h();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        hqd[] hqdVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (hqd hqdVar : (hqd[]) text.getSpans(i2, min, hqd.class)) {
                gqd gqdVar = hqdVar.b;
                int i5 = gqdVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(hqdVar);
                    int spanEnd = text.getSpanEnd(hqdVar);
                    text.removeSpan(hqdVar);
                    if (spanStart < i2) {
                        text.setSpan(new hqd(new gqd(gqdVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new hqd(new gqd(gqdVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        gqd gqdVar2 = new gqd(gqdVar);
                        gqdVar2.a = i6;
                        text.setSpan(new hqd(gqdVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            m04 m04Var = this.X1;
            if (m04Var != null) {
                m04Var.h();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                hqd[] hqdVarArr = (hqd[]) text.getSpans(max, min, hqd.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < hqdVarArr.length; i7++) {
                            hqd hqdVar = hqdVarArr[i7];
                            int i8 = hqdVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(hqdVar);
                                int spanEnd = text.getSpanEnd(hqdVarArr[i7]);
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
            int u0 = ord.u0(ord.Dd, this.d2);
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
            mk4.g(e, true);
        }
        if (this.S1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + an.M(1.0f), 1.0f, this.W1, canvas2);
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
            v4Var.b(new s4(2131296510, qo6.M0(2131744715, null)));
            v4Var.b(new s4(2131296493, qo6.M0(2131753626, null)));
            v4Var.b(new s4(2131296499, qo6.M0(2131748729, null)));
            v4Var.b(new s4(2131296501, qo6.M0(2131747984, null)));
            v4Var.b(new s4(2131296511, qo6.M0(2131743886, null)));
            v4Var.b(new s4(2131296514, qo6.M0(2131743338, null)));
            v4Var.b(new s4(2131296500, qo6.M0(2131751667, null)));
            v4Var.b(new s4(2131296505, qo6.M0(2131745901, null)));
            v4Var.b(new s4(2131296495, qo6.M0(2131750508, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(51.0f));
            mk4.g(e, true);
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
                    this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + an.M(0.5f);
                } catch (Exception e2) {
                    mk4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x13.a(primaryClip.getItemAt(0).getHtmlText()));
                    p24.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                    if (aoVarArr != null) {
                        for (ao aoVar : aoVarArr) {
                            aoVar.applyFontMetrics(getPaint().getFontMetricsInt(), pn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    fj9[] fj9VarArr = (fj9[]) getText().getSpans(max, min, fj9.class);
                    if (fj9VarArr != null && fj9VarArr.length > 0) {
                        fj9[] fj9VarArr2 = (fj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fj9.class);
                        for (int i2 = 0; i2 < fj9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(fj9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(fj9VarArr2[i2].a);
                        }
                    } else {
                        gj9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    an.g(getText().subSequence(max2, min2));
                    an.X(getContext()).closeContextMenu();
                    rt4 rt4Var = this.c1;
                    if (rt4Var != null) {
                        rt4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    an.g(getText().subSequence(max3, min3));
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
            mk4.g(th, true);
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

    public void setDelegate(m04 m04Var) {
        this.X1 = m04Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new eod(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new h04(new l04(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new h04(new l04(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
