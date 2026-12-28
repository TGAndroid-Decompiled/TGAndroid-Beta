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
public class nx3 extends EditTextBoldCursor implements cr4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public qfe S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public lx3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final wie d2;
    public int e2;
    public ze f2;
    public boolean g2;

    public nx3(Context context, wie wieVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = wieVar;
        int u0 = aje.u0(aje.Dd, wieVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new u(this, (byte) 22));
        setClipToPadding(true);
    }

    public final void B(the theVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        sy6.f(theVar, i, selectionEnd, getText(), this.a2);
        if (theVar == null) {
            Editable text = getText();
            for (cm2 cm2Var : (cm2[]) text.getSpans(i, selectionEnd, cm2.class)) {
                text.removeSpan(cm2Var);
            }
            fa9[] fa9VarArr = (fa9[]) text.getSpans(i, selectionEnd, fa9.class);
            for (int i2 = 0; i2 < fa9VarArr.length; i2++) {
                text.removeSpan(fa9VarArr[i2]);
                text.removeSpan(fa9VarArr[i2].s);
                fm fmVar = fa9VarArr[i2].w;
                if (fmVar != null) {
                    text.removeSpan(fmVar);
                }
            }
            if (fa9VarArr.length > 0) {
                g(true);
            }
        }
        lx3 lx3Var = this.X1;
        if (lx3Var != null) {
            lx3Var.l();
        }
    }

    public j3f C(String str) {
        return new j3f(str, null);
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
        lv3 lv3Var = new lv3(i, selectionEnd, this);
        sd sdVar = new sd((byte) 10);
        Pattern pattern = qk.a;
        if (context == null) {
            return;
        }
        wie wieVar = this.d2;
        int i2 = aje.d5;
        if (wieVar != null) {
            v0 = wieVar.f(i2);
            v02 = wieVar.f(aje.b5);
            wieVar.f(aje.sj);
            wieVar.f(aje.wj);
            wieVar.f(aje.y8);
            wieVar.f(aje.A8);
            wieVar.f(aje.c6);
            wieVar.f(aje.Bi);
            wieVar.f(aje.xi);
            wieVar.f(aje.zi);
        } else {
            v0 = aje.v0(null, i2, false);
            v02 = aje.v0(null, aje.b5, false);
            aje.v0(null, aje.sj, false);
            aje.v0(null, aje.wj, false);
            aje.v0(null, aje.y8, false);
            aje.v0(null, aje.A8, false);
            aje.v0(null, aje.c6, false);
            aje.v0(null, aje.Bi, false);
            aje.v0(null, aje.xi, false);
            aje.v0(null, aje.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        i75 i75Var = new i75(context, wieVar);
        ((dz0) i75Var.b).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        wy7 wy7Var = new wy7(context, wieVar);
        wy7Var.setTextColor(i3);
        wy7Var.setTextOffset(nm.M(10.0f));
        wy7Var.setItemCount(5);
        wy7Var.setMinValue(1);
        wy7Var.setMaxValue(31);
        wy7Var.setWrapSelectorWheel(false);
        wy7Var.setFormatter(new sh((byte) 15));
        wy7 wy7Var2 = new wy7(context, wieVar);
        wy7Var2.setTextColor(i3);
        wy7Var2.setTextOffset(-nm.M(10.0f));
        wy7Var2.setItemCount(5);
        wy7Var2.setMinValue(0);
        wy7Var2.setMaxValue(239);
        wy7Var2.setValue(120);
        wy7Var2.setWrapSelectorWheel(false);
        wy7Var2.setFormatter(new oi(calendar, i5, (byte) 0));
        wy7 wy7Var3 = new wy7(context, wieVar);
        wy7Var3.setContentDescriptionCallback(new tb((byte) 1));
        wy7Var3.setWrapSelectorWheel(true);
        wy7Var3.setAllItemsCount(24);
        wy7Var3.setItemCount(5);
        wy7Var3.setTextColor(i3);
        wy7Var3.setTextOffset(nm.M(10.0f));
        wy7Var3.setMinValue(0);
        wy7Var3.setMaxValue(23);
        wy7Var3.setFormatter(new sh((byte) 16));
        wy7 wy7Var4 = new wy7(context, wieVar);
        wy7Var4.setContentDescriptionCallback(new tb((byte) 2));
        wy7Var4.setWrapSelectorWheel(true);
        wy7Var4.setAllItemsCount(60);
        wy7Var4.setItemCount(5);
        wy7Var4.setTextColor(i3);
        wy7Var4.setTextOffset(-nm.M(10.0f));
        wy7Var4.setMinValue(0);
        wy7Var4.setMaxValue(59);
        wy7Var4.setValue(0);
        wy7Var4.setFormatter(new sh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        wy7Var4.setValue(calendar.get(12));
        wy7Var3.setValue(calendar.get(11));
        wy7Var.setValue(calendar.get(5));
        wy7Var2.setValue(calendar.get(2) + 120);
        qfe qfeVar = new qfe(ki6.a0(null, null, 2131742129, "", "").trim(), 16.0f, null);
        qfeVar.o(nm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qfeVar.a();
        qfeVar.l(1);
        qfeVar.m(i3);
        qfe qfeVar2 = new qfe(":", 18.0f, null);
        qfeVar2.o(nm.M(100.0f));
        qfeVar2.a();
        qfeVar2.l(1);
        qfeVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        uj ujVar = new uj(context, wy7Var2, wy7Var, wy7Var3, wy7Var4);
        ujVar.setOrientation(1);
        frameLayout.addView(ujVar, nqh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ujVar.addView(frameLayout2, nqh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131745900, null));
        textView.setTextColor(i3);
        du2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 11));
        f7 f7Var = new f7(context, qfeVar2, wy7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        ujVar.addView(f7Var, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        v61 v61Var = new v61(wieVar, context, true);
        qi qiVar = new qi(v61Var, wy7Var, wy7Var2, wy7Var3, wy7Var4);
        f7Var.addView(wy7Var, nqh.l(0.2f, 0, 270));
        f7Var.addView(wy7Var2, nqh.l(0.4f, 0, 270));
        f7Var.addView(wy7Var3, nqh.l(0.2f, 0, 270));
        f7Var.addView(wy7Var4, nqh.l(0.2f, 0, 270));
        wy7Var.setOnValueChangedListener(qiVar);
        wy7Var2.setOnValueChangedListener(qiVar);
        wy7Var3.setOnValueChangedListener(qiVar);
        wy7Var4.setOnValueChangedListener(qiVar);
        boolean[] zArr = {true};
        v61Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        v61Var.f();
        ujVar.addView(v61Var, nqh.t(-1, 48, 83, 16, 15, 16, 16));
        v61Var.setOnClickListener(new ri(zArr, wy7Var, wy7Var2, wy7Var3, wy7Var4, lv3Var, new int[1], i75Var));
        dz0 dz0Var = (dz0) i75Var.b;
        dz0Var.Q = frameLayout;
        dz0Var.show();
        dz0Var.setOnDismissListener(new h5(sdVar, zArr, (byte) 4));
        dz0Var.p0(i4);
        dz0Var.E(i4);
        qk.c(v61Var, wy7Var, wy7Var2, wy7Var3, wy7Var4);
    }

    public final void E(b92 b92Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(ki6.M0(2131751667, null), ki6.M0(2131743366, null), "http://", true, this.g2, new v01(this, i, selectionEnd, b92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        wie wieVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new the(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new the(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new the(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new the(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new the(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new the(obj6, 0));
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
            int e = fa9.e(getText(), i2, selectionEnd2, false);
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
                wieVar = T.getResourceProvider();
            } else {
                wieVar = null;
            }
            ?? d01Var = new d01(context, null, false, false, 2, wieVar);
            wie wieVar2 = wieVar;
            d01Var.a2 = 1;
            d01Var.b2 = new String[]{"formal", "neutral", "casual"};
            d01Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            d01Var.e2 = true;
            d01Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            d01Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231278);
            int i4 = aje.A6;
            cke.s(imageView, i4, wieVar2, PorterDuff.Mode.SRC_ATOP);
            wu9 d0 = aje.d0(aje.q1(0.1f, aje.u0(i4, d01Var.K0)), 1, -1);
            yje K = cke.K(0.1f, i4);
            imageView.setBackground(d0);
            cke.j(imageView, d0, null, K, wieVar2);
            d01Var.n1.addView(imageView, nqh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            cxh.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new aze(d01Var, (byte) 2));
            String D0 = yye.D0();
            d01Var.Z1 = D0;
            if (D0 == null) {
                d01Var.Z1 = i0f.j();
            }
            d01Var.E1 = false;
            d01Var.D1 = nm.M(12.0f);
            int i5 = aje.U6;
            d01Var.p0(aje.u0(i5, d01Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            d01Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, aje.u0(i5, d01Var.K0)), aje.u0(i5, d01Var.K0), aje.u0(i5, d01Var.K0)}));
            v61 v61Var = new v61(wieVar2, context, true);
            v61Var.setRoundRadius(24);
            d01Var.T1 = v61Var;
            v61Var.setText(ki6.M0(2131747396, null));
            FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = d01Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(v61Var, d);
            d01Var.b.addView(frameLayout, nqh.e(-1, -2, 80));
            int i8 = d01Var.v0;
            int M = nm.M(66.0f);
            kf9 kf9Var = d01Var.m1;
            kf9Var.setPadding(i8, 0, i8, M);
            kf9Var.setClipToPadding(false);
            kf9Var.z1();
            kf9Var.setOnItemClickListener(new k0(d01Var, wieVar2, (byte) 23));
            qe3 qe3Var = new qe3();
            qe3Var.m = false;
            qe3Var.C = false;
            qe3Var.o(h63.h);
            qe3Var.n(350L);
            kf9Var.setItemAnimator(qe3Var);
            d01Var.d2.O(false);
            d01Var.U1 = subSequence;
            eqh.b(subSequence.toString(), new uce((Object) d01Var, (byte) 12), new wte((byte) 5), false);
            d01Var.X1 = new hx3(this, i3, selectionEnd);
            d01Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, mx3 mx3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        wie wieVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, getContext());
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
        cke.X(wcVar, aje.d5, wieVar);
        wcVar.setHintText(str2);
        cke.l(wcVar, 35, aje.F6, wieVar);
        wcVar.setSingleLine(true);
        wcVar.setFocusable(true);
        wcVar.setTransformHintToHeader(true);
        cke.F(wcVar, aje.e6, aje.f6, aje.j7, wieVar);
        wcVar.setImeOptions(6);
        wcVar.setBackgroundDrawable(null);
        wcVar.requestFocus();
        wcVar.setPadding(0, 0, 0, 0);
        cke.C(wcVar, aje.fg, wieVar);
        cke.l(wcVar, 36, aje.gg, wieVar);
        frameLayout.addView(wcVar, nqh.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131747000, null));
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = aje.i6;
        int u0 = aje.u0(i2, wieVar);
        cke.X(textView, i2, wieVar);
        int M = nm.M(6.0f);
        int q1 = aje.q1(0.12f, u0);
        int q12 = aje.q1(0.15f, u0);
        wu9 h0 = aje.h0(M, M, M, M, q1, q12, q12);
        yje K = cke.K(0.12f, i2);
        yje K2 = cke.K(0.15f, i2);
        textView.setBackground(h0);
        cke.j(textView, h0, K, K2, wieVar);
        cxh.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, nqh.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        gh7 gh7Var = new gh7(this, z, wcVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, wcVar, gh7Var, (byte) 27));
        wcVar.addTextChangedListener(new u(gh7Var, (byte) 23));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                tg4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                wcVar.setText(charSequence);
                wcVar.setSelection(0, wcVar.getText().length());
            }
        }
        gh7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(ki6.M0(2131747396, null), new ix3(mx3Var, wcVar, (byte) 0));
        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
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

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            sy6.f(new the(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            lx3 lx3Var = this.X1;
            if (lx3Var != null) {
                lx3Var.l();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        the[] theVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (the theVar : (the[]) text.getSpans(i2, min, the.class)) {
                she sheVar = theVar.b;
                int i5 = sheVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(theVar);
                    int spanEnd = text.getSpanEnd(theVar);
                    text.removeSpan(theVar);
                    if (spanStart < i2) {
                        text.setSpan(new the(new she(sheVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new the(new she(sheVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        she sheVar2 = new she(sheVar);
                        sheVar2.a = i6;
                        text.setSpan(new the(sheVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            lx3 lx3Var = this.X1;
            if (lx3Var != null) {
                lx3Var.l();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                the[] theVarArr = (the[]) text.getSpans(max, min, the.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < theVarArr.length; i7++) {
                            the theVar = theVarArr[i7];
                            int i8 = theVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(theVar);
                                int spanEnd = text.getSpanEnd(theVarArr[i7]);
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
            int u0 = aje.u0(aje.Dd, this.d2);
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
            tg4.g(e, true);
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
            v4Var.b(new s4(2131296510, ki6.M0(2131744715, null)));
            v4Var.b(new s4(2131296493, ki6.M0(2131753626, null)));
            v4Var.b(new s4(2131296499, ki6.M0(2131748729, null)));
            v4Var.b(new s4(2131296501, ki6.M0(2131747984, null)));
            v4Var.b(new s4(2131296511, ki6.M0(2131743886, null)));
            v4Var.b(new s4(2131296514, ki6.M0(2131743338, null)));
            v4Var.b(new s4(2131296500, ki6.M0(2131751667, null)));
            v4Var.b(new s4(2131296505, ki6.M0(2131745901, null)));
            v4Var.b(new s4(2131296495, ki6.M0(2131750508, null)));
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
            tg4.g(e, true);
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
                    tg4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    nz3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                    if (nnVarArr != null) {
                        for (nn nnVar : nnVarArr) {
                            nnVar.applyFontMetrics(getPaint().getFontMetricsInt(), cn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    ea9[] ea9VarArr = (ea9[]) getText().getSpans(max, min, ea9.class);
                    if (ea9VarArr != null && ea9VarArr.length > 0) {
                        ea9[] ea9VarArr2 = (ea9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ea9.class);
                        for (int i2 = 0; i2 < ea9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(ea9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(ea9VarArr2[i2].a);
                        }
                    } else {
                        fa9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    nm.g(getText().subSequence(max2, min2));
                    nm.X(getContext()).closeContextMenu();
                    tp4 tp4Var = this.c1;
                    if (tp4Var != null) {
                        tp4Var.finish();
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
            tg4.g(th, true);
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

    public void setDelegate(lx3 lx3Var) {
        this.X1 = lx3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new qfe(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new gx3(new kx3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new gx3(new kx3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
