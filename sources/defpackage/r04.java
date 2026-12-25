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
public class r04 extends EditTextBoldCursor implements ev4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public t3c S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public p04 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final z6c d2;
    public int e2;
    public ef f2;
    public boolean g2;

    public r04(Context context, z6c z6cVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = z6cVar;
        int u0 = d7c.u0(d7c.Dd, z6cVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(w5c w5cVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        i57.f(w5cVar, i, selectionEnd, getText(), this.a2);
        if (w5cVar == null) {
            Editable text = getText();
            for (xo2 xo2Var : (xo2[]) text.getSpans(i, selectionEnd, xo2.class)) {
                text.removeSpan(xo2Var);
            }
            li9[] li9VarArr = (li9[]) text.getSpans(i, selectionEnd, li9.class);
            for (int i2 = 0; i2 < li9VarArr.length; i2++) {
                text.removeSpan(li9VarArr[i2]);
                text.removeSpan(li9VarArr[i2].s);
                um umVar = li9VarArr[i2].w;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
            }
            if (li9VarArr.length > 0) {
                g(true);
            }
        }
        p04 p04Var = this.X1;
        if (p04Var != null) {
            p04Var.u();
        }
    }

    public esc C(String str) {
        return new esc(str, null);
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
        qy3 qy3Var = new qy3(i, selectionEnd, this);
        wd wdVar = new wd((byte) 10);
        Pattern pattern = el.a;
        if (context == null) {
            return;
        }
        z6c z6cVar = this.d2;
        int i2 = d7c.d5;
        if (z6cVar != null) {
            v0 = z6cVar.f(i2);
            v02 = z6cVar.f(d7c.b5);
            z6cVar.f(d7c.sj);
            z6cVar.f(d7c.wj);
            z6cVar.f(d7c.y8);
            z6cVar.f(d7c.A8);
            z6cVar.f(d7c.c6);
            z6cVar.f(d7c.Bi);
            z6cVar.f(d7c.xi);
            z6cVar.f(d7c.zi);
        } else {
            v0 = d7c.v0(null, i2, false);
            v02 = d7c.v0(null, d7c.b5, false);
            d7c.v0(null, d7c.sj, false);
            d7c.v0(null, d7c.wj, false);
            d7c.v0(null, d7c.y8, false);
            d7c.v0(null, d7c.A8, false);
            d7c.v0(null, d7c.c6, false);
            d7c.v0(null, d7c.Bi, false);
            d7c.v0(null, d7c.xi, false);
            d7c.v0(null, d7c.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        t58 t58Var = new t58(context, z6cVar);
        t58Var.setTextColor(i3);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        t58Var.setMinValue(1);
        t58Var.setMaxValue(31);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new wh((byte) 15));
        t58 t58Var2 = new t58(context, z6cVar);
        t58Var2.setTextColor(i3);
        t58Var2.setTextOffset(-cn.M(10.0f));
        t58Var2.setItemCount(5);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(239);
        t58Var2.setValue(120);
        t58Var2.setWrapSelectorWheel(false);
        t58Var2.setFormatter(new ri(calendar, i5, (byte) 0));
        t58 t58Var3 = new t58(context, z6cVar);
        t58Var3.setContentDescriptionCallback(new vb((byte) 1));
        t58Var3.setWrapSelectorWheel(true);
        t58Var3.setAllItemsCount(24);
        t58Var3.setItemCount(5);
        t58Var3.setTextColor(i3);
        t58Var3.setTextOffset(cn.M(10.0f));
        t58Var3.setMinValue(0);
        t58Var3.setMaxValue(23);
        t58Var3.setFormatter(new wh((byte) 16));
        t58 t58Var4 = new t58(context, z6cVar);
        t58Var4.setContentDescriptionCallback(new vb((byte) 2));
        t58Var4.setWrapSelectorWheel(true);
        t58Var4.setAllItemsCount(60);
        t58Var4.setItemCount(5);
        t58Var4.setTextColor(i3);
        t58Var4.setTextOffset(-cn.M(10.0f));
        t58Var4.setMinValue(0);
        t58Var4.setMaxValue(59);
        t58Var4.setValue(0);
        t58Var4.setFormatter(new wh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        t58Var4.setValue(calendar.get(12));
        t58Var3.setValue(calendar.get(11));
        t58Var.setValue(calendar.get(5));
        t58Var2.setValue(calendar.get(2) + 120);
        t3c t3cVar = new t3c(uo6.a0(null, null, 2131742129, "", "").trim(), 16.0f, null);
        t3cVar.o(cn.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t3cVar.a();
        t3cVar.l(1);
        t3cVar.m(i3);
        t3c t3cVar2 = new t3c(":", 18.0f, null);
        t3cVar2.o(cn.M(100.0f));
        t3cVar2.a();
        t3cVar2.l(1);
        t3cVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        fk fkVar = new fk(context, t58Var2, t58Var, t58Var3, t58Var4);
        fkVar.setOrientation(1);
        frameLayout.addView(fkVar, eff.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        fkVar.addView(frameLayout2, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131745900, null));
        textView.setTextColor(i3);
        yw2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, t3cVar2, t58Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        fkVar.addView(h7Var, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d81 d81Var = new d81(z6cVar, context, true);
        si siVar = new si(d81Var, t58Var, t58Var2, t58Var3, t58Var4);
        h7Var.addView(t58Var, eff.l(0.2f, 0, 270));
        h7Var.addView(t58Var2, eff.l(0.4f, 0, 270));
        h7Var.addView(t58Var3, eff.l(0.2f, 0, 270));
        h7Var.addView(t58Var4, eff.l(0.2f, 0, 270));
        t58Var.setOnValueChangedListener(siVar);
        t58Var2.setOnValueChangedListener(siVar);
        t58Var3.setOnValueChangedListener(siVar);
        t58Var4.setOnValueChangedListener(siVar);
        boolean[] zArr = {true};
        d81Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        d81Var.f();
        fkVar.addView(d81Var, eff.t(-1, 48, 83, 16, 15, 16, 16));
        d81Var.setOnClickListener(new ti(zArr, t58Var, t58Var2, t58Var3, t58Var4, qy3Var, new int[1], wvdVar));
        h01 h01Var = (h01) obj;
        h01Var.Q = frameLayout;
        h01Var.show();
        h01Var.setOnDismissListener(new h5(wdVar, zArr, (byte) 4));
        h01Var.o0(i4);
        h01Var.F(i4);
        el.c(d81Var, t58Var, t58Var2, t58Var3, t58Var4);
    }

    public final void E(gb2 gb2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(uo6.M0(2131751667, null), uo6.M0(2131743366, null), "http://", true, this.g2, new b21(this, i, selectionEnd, gb2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        z6c z6cVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new w5c(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new w5c(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new w5c(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new w5c(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new w5c(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new w5c(obj6, 0));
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
            int e = li9.e(getText(), i2, selectionEnd2, false);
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
                z6cVar = T.getResourceProvider();
            } else {
                z6cVar = null;
            }
            ?? j11Var = new j11(context, null, false, false, 2, z6cVar);
            z6c z6cVar2 = z6cVar;
            j11Var.a2 = 1;
            j11Var.b2 = new String[]{"formal", "neutral", "casual"};
            j11Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            j11Var.e2 = true;
            j11Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            j11Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231278);
            int i4 = d7c.A6;
            f8c.s(imageView, i4, z6cVar2, PorterDuff.Mode.SRC_ATOP);
            k3a d0 = d7c.d0(d7c.q1(0.1f, d7c.u0(i4, j11Var.K0)), 1, -1);
            b8c K = f8c.K(0.1f, i4);
            imageView.setBackground(d0);
            f8c.j(imageView, d0, null, K, z6cVar2);
            j11Var.n1.addView(imageView, eff.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            slf.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new qnc(j11Var, (byte) 2));
            String D0 = onc.D0();
            j11Var.Z1 = D0;
            if (D0 == null) {
                j11Var.Z1 = yoc.j();
            }
            j11Var.E1 = false;
            j11Var.D1 = cn.M(12.0f);
            int i5 = d7c.U6;
            j11Var.o0(d7c.u0(i5, j11Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            j11Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, d7c.u0(i5, j11Var.K0)), d7c.u0(i5, j11Var.K0), d7c.u0(i5, j11Var.K0)}));
            d81 d81Var = new d81(z6cVar2, context, true);
            d81Var.setRoundRadius(24);
            j11Var.T1 = d81Var;
            d81Var.setText(uo6.M0(2131747396, null));
            FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = j11Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(d81Var, d);
            j11Var.b.addView(frameLayout, eff.e(-1, -2, 80));
            int i8 = j11Var.v0;
            int M = cn.M(66.0f);
            un9 un9Var = j11Var.m1;
            un9Var.setPadding(i8, 0, i8, M);
            un9Var.setClipToPadding(false);
            un9Var.z1();
            un9Var.setOnItemClickListener(new k0(j11Var, z6cVar2, (byte) 23));
            rh3 rh3Var = new rh3();
            rh3Var.m = false;
            rh3Var.C = false;
            rh3Var.o(k93.h);
            rh3Var.n(350L);
            un9Var.setItemAnimator(rh3Var);
            j11Var.d2.O(false);
            j11Var.U1 = subSequence;
            yef.b(subSequence.toString(), new p0c((Object) j11Var, (byte) 12), new qac((byte) 8), false);
            j11Var.X1 = new m04(this, i3, selectionEnd);
            j11Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, q04 q04Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        z6c z6cVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        ef efVar = alertDialog$Builder2.a;
        efVar.V = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final ad adVar = new ad(getContext(), (byte) 4);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        adVar.setTextSize(1, 18.0f);
        adVar.setText(str4);
        f8c.X(adVar, d7c.d5, z6cVar);
        adVar.setHintText(str2);
        f8c.l(adVar, 35, d7c.F6, z6cVar);
        adVar.setSingleLine(true);
        adVar.setFocusable(true);
        adVar.setTransformHintToHeader(true);
        f8c.F(adVar, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        adVar.setImeOptions(6);
        adVar.setBackgroundDrawable(null);
        adVar.requestFocus();
        adVar.setPadding(0, 0, 0, 0);
        f8c.C(adVar, d7c.fg, z6cVar);
        f8c.l(adVar, 36, d7c.gg, z6cVar);
        frameLayout.addView(adVar, eff.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131747000, null));
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = d7c.i6;
        int u0 = d7c.u0(i2, z6cVar);
        f8c.X(textView, i2, z6cVar);
        int M = cn.M(6.0f);
        int q1 = d7c.q1(0.12f, u0);
        int q12 = d7c.q1(0.15f, u0);
        k3a h0 = d7c.h0(M, M, M, M, q1, q12, q12);
        b8c K = f8c.K(0.12f, i2);
        b8c K2 = f8c.K(0.15f, i2);
        textView.setBackground(h0);
        f8c.j(textView, h0, K, K2, z6cVar);
        slf.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, eff.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        bo7 bo7Var = new bo7(this, z, adVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, adVar, bo7Var, (byte) 27));
        adVar.addTextChangedListener(new d7(bo7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                rk4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                adVar.setText(charSequence);
                adVar.setSelection(0, adVar.getText().length());
            }
        }
        bo7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(uo6.M0(2131747396, null), new jb2(q04Var, adVar, (byte) 29));
        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = efVar;
            efVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ad adVar2 = adVar;
                    switch (b) {
                        case 0:
                            adVar2.requestFocus();
                            cn.I3(adVar2);
                            return;
                        default:
                            adVar2.requestFocus();
                            cn.I3(adVar2);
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
                            cn.I3(adVar2);
                            return;
                        default:
                            adVar2.requestFocus();
                            cn.I3(adVar2);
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
            int M2 = cn.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = cn.M(36.0f);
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
            i57.f(new w5c(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            p04 p04Var = this.X1;
            if (p04Var != null) {
                p04Var.u();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        w5c[] w5cVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (w5c w5cVar : (w5c[]) text.getSpans(i2, min, w5c.class)) {
                v5c v5cVar = w5cVar.b;
                int i5 = v5cVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(w5cVar);
                    int spanEnd = text.getSpanEnd(w5cVar);
                    text.removeSpan(w5cVar);
                    if (spanStart < i2) {
                        text.setSpan(new w5c(new v5c(v5cVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new w5c(new v5c(v5cVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        v5c v5cVar2 = new v5c(v5cVar);
                        v5cVar2.a = i6;
                        text.setSpan(new w5c(v5cVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            p04 p04Var = this.X1;
            if (p04Var != null) {
                p04Var.u();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                w5c[] w5cVarArr = (w5c[]) text.getSpans(max, min, w5c.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < w5cVarArr.length; i7++) {
                            w5c w5cVar = w5cVarArr[i7];
                            int i8 = w5cVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(w5cVar);
                                int spanEnd = text.getSpanEnd(w5cVarArr[i7]);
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
            int u0 = d7c.u0(d7c.Dd, this.d2);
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
            rk4.g(e, true);
        }
        if (this.S1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + cn.M(1.0f), 1.0f, this.W1, canvas2);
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
            v4Var.b(new s4(2131296510, uo6.M0(2131744715, null)));
            v4Var.b(new s4(2131296493, uo6.M0(2131753626, null)));
            v4Var.b(new s4(2131296499, uo6.M0(2131748729, null)));
            v4Var.b(new s4(2131296501, uo6.M0(2131747984, null)));
            v4Var.b(new s4(2131296511, uo6.M0(2131743886, null)));
            v4Var.b(new s4(2131296514, uo6.M0(2131743338, null)));
            v4Var.b(new s4(2131296500, uo6.M0(2131751667, null)));
            v4Var.b(new s4(2131296505, uo6.M0(2131745901, null)));
            v4Var.b(new s4(2131296495, uo6.M0(2131750508, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(51.0f));
            rk4.g(e, true);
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
                    this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + cn.M(0.5f);
                } catch (Exception e2) {
                    rk4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d23.a(primaryClip.getItemAt(0).getHtmlText()));
                    s24.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                    if (coVarArr != null) {
                        for (co coVar : coVarArr) {
                            coVar.applyFontMetrics(getPaint().getFontMetricsInt(), rn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    ki9[] ki9VarArr = (ki9[]) getText().getSpans(max, min, ki9.class);
                    if (ki9VarArr != null && ki9VarArr.length > 0) {
                        ki9[] ki9VarArr2 = (ki9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ki9.class);
                        for (int i2 = 0; i2 < ki9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(ki9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(ki9VarArr2[i2].a);
                        }
                    } else {
                        li9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    cn.g(getText().subSequence(max2, min2));
                    cn.X(getContext()).closeContextMenu();
                    wt4 wt4Var = this.c1;
                    if (wt4Var != null) {
                        wt4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    cn.g(getText().subSequence(max3, min3));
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
            rk4.g(th, true);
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

    public void setDelegate(p04 p04Var) {
        this.X1 = p04Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new t3c(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new l04(new o04(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new l04(new o04(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
