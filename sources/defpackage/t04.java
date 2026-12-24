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
public class t04 extends EditTextBoldCursor implements gv4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public z4c S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public r04 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final h8c d2;
    public int e2;
    public ef f2;
    public boolean g2;

    public t04(Context context, h8c h8cVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = h8cVar;
        int u0 = l8c.u0(l8c.Dd, h8cVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(d7c d7cVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        x57.f(d7cVar, i, selectionEnd, getText(), this.a2);
        if (d7cVar == null) {
            Editable text = getText();
            for (zo2 zo2Var : (zo2[]) text.getSpans(i, selectionEnd, zo2.class)) {
                text.removeSpan(zo2Var);
            }
            lj9[] lj9VarArr = (lj9[]) text.getSpans(i, selectionEnd, lj9.class);
            for (int i2 = 0; i2 < lj9VarArr.length; i2++) {
                text.removeSpan(lj9VarArr[i2]);
                text.removeSpan(lj9VarArr[i2].s);
                um umVar = lj9VarArr[i2].w;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
            }
            if (lj9VarArr.length > 0) {
                g(true);
            }
        }
        r04 r04Var = this.X1;
        if (r04Var != null) {
            r04Var.u();
        }
    }

    public ntc C(String str) {
        return new ntc(str, null);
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
        sy3 sy3Var = new sy3(i, selectionEnd, this);
        wd wdVar = new wd((byte) 10);
        Pattern pattern = el.a;
        if (context == null) {
            return;
        }
        h8c h8cVar = this.d2;
        int i2 = l8c.d5;
        if (h8cVar != null) {
            v0 = h8cVar.f(i2);
            v02 = h8cVar.f(l8c.b5);
            h8cVar.f(l8c.sj);
            h8cVar.f(l8c.wj);
            h8cVar.f(l8c.y8);
            h8cVar.f(l8c.A8);
            h8cVar.f(l8c.c6);
            h8cVar.f(l8c.Bi);
            h8cVar.f(l8c.xi);
            h8cVar.f(l8c.zi);
        } else {
            v0 = l8c.v0(null, i2, false);
            v02 = l8c.v0(null, l8c.b5, false);
            l8c.v0(null, l8c.sj, false);
            l8c.v0(null, l8c.wj, false);
            l8c.v0(null, l8c.y8, false);
            l8c.v0(null, l8c.A8, false);
            l8c.v0(null, l8c.c6, false);
            l8c.v0(null, l8c.Bi, false);
            l8c.v0(null, l8c.xi, false);
            l8c.v0(null, l8c.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        h68 h68Var = new h68(context, h8cVar);
        h68Var.setTextColor(i3);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        h68Var.setMinValue(1);
        h68Var.setMaxValue(31);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new wh((byte) 15));
        h68 h68Var2 = new h68(context, h8cVar);
        h68Var2.setTextColor(i3);
        h68Var2.setTextOffset(-cn.M(10.0f));
        h68Var2.setItemCount(5);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(239);
        h68Var2.setValue(120);
        h68Var2.setWrapSelectorWheel(false);
        h68Var2.setFormatter(new ri(calendar, i5, (byte) 0));
        h68 h68Var3 = new h68(context, h8cVar);
        h68Var3.setContentDescriptionCallback(new vb((byte) 1));
        h68Var3.setWrapSelectorWheel(true);
        h68Var3.setAllItemsCount(24);
        h68Var3.setItemCount(5);
        h68Var3.setTextColor(i3);
        h68Var3.setTextOffset(cn.M(10.0f));
        h68Var3.setMinValue(0);
        h68Var3.setMaxValue(23);
        h68Var3.setFormatter(new wh((byte) 16));
        h68 h68Var4 = new h68(context, h8cVar);
        h68Var4.setContentDescriptionCallback(new vb((byte) 2));
        h68Var4.setWrapSelectorWheel(true);
        h68Var4.setAllItemsCount(60);
        h68Var4.setItemCount(5);
        h68Var4.setTextColor(i3);
        h68Var4.setTextOffset(-cn.M(10.0f));
        h68Var4.setMinValue(0);
        h68Var4.setMaxValue(59);
        h68Var4.setValue(0);
        h68Var4.setFormatter(new wh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        h68Var4.setValue(calendar.get(12));
        h68Var3.setValue(calendar.get(11));
        h68Var.setValue(calendar.get(5));
        h68Var2.setValue(calendar.get(2) + 120);
        z4c z4cVar = new z4c(xo6.a0(null, null, 2131742126, "", "").trim(), 16.0f, null);
        z4cVar.o(cn.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        z4cVar.a();
        z4cVar.l(1);
        z4cVar.m(i3);
        z4c z4cVar2 = new z4c(":", 18.0f, null);
        z4cVar2.o(cn.M(100.0f));
        z4cVar2.a();
        z4cVar2.l(1);
        z4cVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        fk fkVar = new fk(context, h68Var2, h68Var, h68Var3, h68Var4);
        fkVar.setOrientation(1);
        frameLayout.addView(fkVar, mgf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        fkVar.addView(frameLayout2, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131745897, null));
        textView.setTextColor(i3);
        ax2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, z4cVar2, h68Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        fkVar.addView(h7Var, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f81 f81Var = new f81(h8cVar, context, true);
        si siVar = new si(f81Var, h68Var, h68Var2, h68Var3, h68Var4);
        h7Var.addView(h68Var, mgf.l(0.2f, 0, 270));
        h7Var.addView(h68Var2, mgf.l(0.4f, 0, 270));
        h7Var.addView(h68Var3, mgf.l(0.2f, 0, 270));
        h7Var.addView(h68Var4, mgf.l(0.2f, 0, 270));
        h68Var.setOnValueChangedListener(siVar);
        h68Var2.setOnValueChangedListener(siVar);
        h68Var3.setOnValueChangedListener(siVar);
        h68Var4.setOnValueChangedListener(siVar);
        boolean[] zArr = {true};
        f81Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        f81Var.f();
        fkVar.addView(f81Var, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        f81Var.setOnClickListener(new ti(zArr, h68Var, h68Var2, h68Var3, h68Var4, sy3Var, new int[1], fxdVar));
        i01 i01Var = (i01) obj;
        i01Var.Q = frameLayout;
        i01Var.show();
        i01Var.setOnDismissListener(new h5(wdVar, zArr, (byte) 4));
        i01Var.o0(i4);
        i01Var.F(i4);
        el.c(f81Var, h68Var, h68Var2, h68Var3, h68Var4);
    }

    public final void E(ib2 ib2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(xo6.M0(2131751667, null), xo6.M0(2131743363, null), "http://", true, this.g2, new d21(this, i, selectionEnd, ib2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        h8c h8cVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new d7c(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new d7c(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new d7c(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new d7c(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new d7c(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new d7c(obj6, 0));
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
            int e = lj9.e(getText(), i2, selectionEnd2, false);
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
                h8cVar = T.getResourceProvider();
            } else {
                h8cVar = null;
            }
            ?? k11Var = new k11(context, null, false, false, 2, h8cVar);
            h8c h8cVar2 = h8cVar;
            k11Var.a2 = 1;
            k11Var.b2 = new String[]{"formal", "neutral", "casual"};
            k11Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            k11Var.e2 = true;
            k11Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            k11Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231278);
            int i4 = l8c.A6;
            n9c.s(imageView, i4, h8cVar2, PorterDuff.Mode.SRC_ATOP);
            l4a d0 = l8c.d0(l8c.q1(0.1f, l8c.u0(i4, k11Var.K0)), 1, -1);
            j9c K = n9c.K(0.1f, i4);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, K, h8cVar2);
            k11Var.n1.addView(imageView, mgf.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            anf.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new xoc(k11Var, (byte) 2));
            String D0 = voc.D0();
            k11Var.Z1 = D0;
            if (D0 == null) {
                k11Var.Z1 = hqc.j();
            }
            k11Var.E1 = false;
            k11Var.D1 = cn.M(12.0f);
            int i5 = l8c.U6;
            k11Var.o0(l8c.u0(i5, k11Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            k11Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, l8c.u0(i5, k11Var.K0)), l8c.u0(i5, k11Var.K0), l8c.u0(i5, k11Var.K0)}));
            f81 f81Var = new f81(h8cVar2, context, true);
            f81Var.setRoundRadius(24);
            k11Var.T1 = f81Var;
            f81Var.setText(xo6.M0(2131747393, null));
            FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = k11Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(f81Var, d);
            k11Var.b.addView(frameLayout, mgf.e(-1, -2, 80));
            int i8 = k11Var.v0;
            int M = cn.M(66.0f);
            uo9 uo9Var = k11Var.m1;
            uo9Var.setPadding(i8, 0, i8, M);
            uo9Var.setClipToPadding(false);
            uo9Var.z1();
            uo9Var.setOnItemClickListener(new k0(k11Var, h8cVar2, (byte) 23));
            th3 th3Var = new th3();
            th3Var.m = false;
            th3Var.C = false;
            th3Var.o(m93.h);
            th3Var.n(350L);
            uo9Var.setItemAnimator(th3Var);
            k11Var.d2.O(false);
            k11Var.U1 = subSequence;
            ggf.b(subSequence.toString(), new jzb((Object) k11Var, (byte) 13), new w5c((byte) 10), false);
            k11Var.X1 = new o04(this, i3, selectionEnd);
            k11Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, s04 s04Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        h8c h8cVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, getContext());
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
        n9c.X(adVar, l8c.d5, h8cVar);
        adVar.setHintText(str2);
        n9c.l(adVar, 35, l8c.F6, h8cVar);
        adVar.setSingleLine(true);
        adVar.setFocusable(true);
        adVar.setTransformHintToHeader(true);
        n9c.F(adVar, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        adVar.setImeOptions(6);
        adVar.setBackgroundDrawable(null);
        adVar.requestFocus();
        adVar.setPadding(0, 0, 0, 0);
        n9c.C(adVar, l8c.fg, h8cVar);
        n9c.l(adVar, 36, l8c.gg, h8cVar);
        frameLayout.addView(adVar, mgf.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131746997, null));
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = l8c.i6;
        int u0 = l8c.u0(i2, h8cVar);
        n9c.X(textView, i2, h8cVar);
        int M = cn.M(6.0f);
        int q1 = l8c.q1(0.12f, u0);
        int q12 = l8c.q1(0.15f, u0);
        l4a h0 = l8c.h0(M, M, M, M, q1, q12, q12);
        j9c K = n9c.K(0.12f, i2);
        j9c K2 = n9c.K(0.15f, i2);
        textView.setBackground(h0);
        n9c.j(textView, h0, K, K2, h8cVar);
        anf.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, mgf.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        oo7 oo7Var = new oo7(this, z, adVar, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, adVar, oo7Var, (byte) 27));
        adVar.addTextChangedListener(new d7(oo7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                tk4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                adVar.setText(charSequence);
                adVar.setSelection(0, adVar.getText().length());
            }
        }
        oo7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(xo6.M0(2131747393, null), new lb2(s04Var, adVar, (byte) 29));
        alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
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
            x57.f(new d7c(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            r04 r04Var = this.X1;
            if (r04Var != null) {
                r04Var.u();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        d7c[] d7cVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (d7c d7cVar : (d7c[]) text.getSpans(i2, min, d7c.class)) {
                c7c c7cVar = d7cVar.b;
                int i5 = c7cVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(d7cVar);
                    int spanEnd = text.getSpanEnd(d7cVar);
                    text.removeSpan(d7cVar);
                    if (spanStart < i2) {
                        text.setSpan(new d7c(new c7c(c7cVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new d7c(new c7c(c7cVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        c7c c7cVar2 = new c7c(c7cVar);
                        c7cVar2.a = i6;
                        text.setSpan(new d7c(c7cVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            r04 r04Var = this.X1;
            if (r04Var != null) {
                r04Var.u();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                d7c[] d7cVarArr = (d7c[]) text.getSpans(max, min, d7c.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < d7cVarArr.length; i7++) {
                            d7c d7cVar = d7cVarArr[i7];
                            int i8 = d7cVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(d7cVar);
                                int spanEnd = text.getSpanEnd(d7cVarArr[i7]);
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
            int u0 = l8c.u0(l8c.Dd, this.d2);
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
            tk4.g(e, true);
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
            v4Var.b(new s4(2131296510, xo6.M0(2131744712, null)));
            v4Var.b(new s4(2131296493, xo6.M0(2131753626, null)));
            v4Var.b(new s4(2131296499, xo6.M0(2131748726, null)));
            v4Var.b(new s4(2131296501, xo6.M0(2131747981, null)));
            v4Var.b(new s4(2131296511, xo6.M0(2131743883, null)));
            v4Var.b(new s4(2131296514, xo6.M0(2131743335, null)));
            v4Var.b(new s4(2131296500, xo6.M0(2131751667, null)));
            v4Var.b(new s4(2131296505, xo6.M0(2131745898, null)));
            v4Var.b(new s4(2131296495, xo6.M0(2131750508, null)));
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
            tk4.g(e, true);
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
                    tk4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f23.a(primaryClip.getItemAt(0).getHtmlText()));
                    u24.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                    if (coVarArr != null) {
                        for (co coVar : coVarArr) {
                            coVar.applyFontMetrics(getPaint().getFontMetricsInt(), rn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    kj9[] kj9VarArr = (kj9[]) getText().getSpans(max, min, kj9.class);
                    if (kj9VarArr != null && kj9VarArr.length > 0) {
                        kj9[] kj9VarArr2 = (kj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kj9.class);
                        for (int i2 = 0; i2 < kj9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(kj9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(kj9VarArr2[i2].a);
                        }
                    } else {
                        lj9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    cn.g(getText().subSequence(max2, min2));
                    cn.X(getContext()).closeContextMenu();
                    yt4 yt4Var = this.c1;
                    if (yt4Var != null) {
                        yt4Var.finish();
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
            tk4.g(th, true);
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

    public void setDelegate(r04 r04Var) {
        this.X1 = r04Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new z4c(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new n04(new q04(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new n04(new q04(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
