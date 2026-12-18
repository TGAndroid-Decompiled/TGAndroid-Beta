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
public class lz3 extends EditTextBoldCursor implements bu4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String Q1;
    public StaticLayout R1;
    public y2c S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public jz3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final f6c d2;
    public int e2;
    public ee f2;
    public boolean g2;

    public lz3(Context context, f6c f6cVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = f6cVar;
        int u0 = j6c.u0(j6c.Dd, f6cVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(b5c b5cVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        l47.f(b5cVar, i, selectionEnd, getText(), this.a2);
        if (b5cVar == null) {
            Editable text = getText();
            for (xn2 xn2Var : (xn2[]) text.getSpans(i, selectionEnd, xn2.class)) {
                text.removeSpan(xn2Var);
            }
            rh9[] rh9VarArr = (rh9[]) text.getSpans(i, selectionEnd, rh9.class);
            for (int i2 = 0; i2 < rh9VarArr.length; i2++) {
                text.removeSpan(rh9VarArr[i2]);
                text.removeSpan(rh9VarArr[i2].s);
                ul ulVar = rh9VarArr[i2].w;
                if (ulVar != null) {
                    text.removeSpan(ulVar);
                }
            }
            if (rh9VarArr.length > 0) {
                g(true);
            }
        }
        jz3 jz3Var = this.X1;
        if (jz3Var != null) {
            jz3Var.i();
        }
    }

    public frc C(String str) {
        return new frc(str, null);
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
        kx3 kx3Var = new kx3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = ek.a;
        if (context == null) {
            return;
        }
        f6c f6cVar = this.d2;
        int i2 = j6c.d5;
        if (f6cVar != null) {
            v0 = f6cVar.f(i2);
            v02 = f6cVar.f(j6c.b5);
            f6cVar.f(j6c.sj);
            f6cVar.f(j6c.wj);
            f6cVar.f(j6c.y8);
            f6cVar.f(j6c.A8);
            f6cVar.f(j6c.c6);
            f6cVar.f(j6c.Bi);
            f6cVar.f(j6c.xi);
            f6cVar.f(j6c.zi);
        } else {
            v0 = j6c.v0(null, i2, false);
            v02 = j6c.v0(null, j6c.b5, false);
            j6c.v0(null, j6c.sj, false);
            j6c.v0(null, j6c.wj, false);
            j6c.v0(null, j6c.y8, false);
            j6c.v0(null, j6c.A8, false);
            j6c.v0(null, j6c.c6, false);
            j6c.v0(null, j6c.Bi, false);
            j6c.v0(null, j6c.xi, false);
            j6c.v0(null, j6c.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        s48 s48Var = new s48(context, f6cVar);
        s48Var.setTextColor(i3);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        s48Var.setMinValue(1);
        s48Var.setMaxValue(31);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new wg((byte) 15));
        s48 s48Var2 = new s48(context, f6cVar);
        s48Var2.setTextColor(i3);
        s48Var2.setTextOffset(-cm.M(10.0f));
        s48Var2.setItemCount(5);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(239);
        s48Var2.setValue(120);
        s48Var2.setWrapSelectorWheel(false);
        s48Var2.setFormatter(new rh(calendar, i5, (byte) 0));
        s48 s48Var3 = new s48(context, f6cVar);
        s48Var3.setContentDescriptionCallback(new vb((byte) 1));
        s48Var3.setWrapSelectorWheel(true);
        s48Var3.setAllItemsCount(24);
        s48Var3.setItemCount(5);
        s48Var3.setTextColor(i3);
        s48Var3.setTextOffset(cm.M(10.0f));
        s48Var3.setMinValue(0);
        s48Var3.setMaxValue(23);
        s48Var3.setFormatter(new wg((byte) 16));
        s48 s48Var4 = new s48(context, f6cVar);
        s48Var4.setContentDescriptionCallback(new vb((byte) 2));
        s48Var4.setWrapSelectorWheel(true);
        s48Var4.setAllItemsCount(60);
        s48Var4.setItemCount(5);
        s48Var4.setTextColor(i3);
        s48Var4.setTextOffset(-cm.M(10.0f));
        s48Var4.setMinValue(0);
        s48Var4.setMaxValue(59);
        s48Var4.setValue(0);
        s48Var4.setFormatter(new wg((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        s48Var4.setValue(calendar.get(12));
        s48Var3.setValue(calendar.get(11));
        s48Var.setValue(calendar.get(5));
        s48Var2.setValue(calendar.get(2) + 120);
        y2c y2cVar = new y2c(on6.a0(null, null, 2131742202, "", "").trim(), 16.0f, null);
        y2cVar.o(cm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        y2cVar.a();
        y2cVar.l(1);
        y2cVar.m(i3);
        y2c y2cVar2 = new y2c(":", 18.0f, null);
        y2cVar2.o(cm.M(100.0f));
        y2cVar2.a();
        y2cVar2.l(1);
        y2cVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        fj fjVar = new fj(context, s48Var2, s48Var, s48Var3, s48Var4);
        fjVar.setOrientation(1);
        frameLayout.addView(fjVar, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        fjVar.addView(frameLayout2, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131745942, null));
        textView.setTextColor(i3);
        xv2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, y2cVar2, s48Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        fjVar.addView(h7Var, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f71 f71Var = new f71(f6cVar, context, true);
        sh shVar = new sh(f71Var, s48Var, s48Var2, s48Var3, s48Var4);
        h7Var.addView(s48Var, zdf.l(0.2f, 0, 270));
        h7Var.addView(s48Var2, zdf.l(0.4f, 0, 270));
        h7Var.addView(s48Var3, zdf.l(0.2f, 0, 270));
        h7Var.addView(s48Var4, zdf.l(0.2f, 0, 270));
        s48Var.setOnValueChangedListener(shVar);
        s48Var2.setOnValueChangedListener(shVar);
        s48Var3.setOnValueChangedListener(shVar);
        s48Var4.setOnValueChangedListener(shVar);
        boolean[] zArr = {true};
        f71Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        f71Var.f();
        fjVar.addView(f71Var, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        f71Var.setOnClickListener(new th(zArr, s48Var, s48Var2, s48Var3, s48Var4, kx3Var, new int[1], sudVar));
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = frameLayout;
        jz0Var.show();
        jz0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        jz0Var.n0(i4);
        jz0Var.E(i4);
        ek.c(f71Var, s48Var, s48Var2, s48Var3, s48Var4);
    }

    public final void E(la2 la2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i >= 0 && (selectionEnd = this.Z1) >= 0) {
            this.Z1 = -1;
            this.Y1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(on6.M0(2131751703, null), on6.M0(2131743439, null), "http://", true, this.g2, new d11(this, i, selectionEnd, la2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        f6c f6cVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new b5c(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new b5c(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new b5c(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new b5c(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new b5c(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new b5c(obj6, 0));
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
            int e = rh9.e(getText(), i2, selectionEnd2, false);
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
            e S = LaunchActivity.S();
            Context context = getContext();
            if (S != null) {
                f6cVar = S.getResourceProvider();
            } else {
                f6cVar = null;
            }
            ?? k01Var = new k01(context, null, false, false, 2, f6cVar);
            f6c f6cVar2 = f6cVar;
            k01Var.a2 = 1;
            k01Var.b2 = new String[]{"formal", "neutral", "casual"};
            k01Var.c2 = new String[]{"Formal", "Neutral", "Casual"};
            k01Var.e2 = true;
            k01Var.f2 = -1;
            ImageView imageView = new ImageView(context);
            k01Var.R1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231277);
            int i4 = j6c.A6;
            m7c.s(imageView, i4, f6cVar2, PorterDuff.Mode.SRC_ATOP);
            w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.u0(i4, k01Var.K0)), 1, -1);
            i7c K = m7c.K(0.1f, i4);
            imageView.setBackground(c0);
            m7c.j(imageView, c0, null, K, f6cVar2);
            k01Var.n1.addView(imageView, zdf.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            nkf.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new tmc(k01Var, (byte) 2));
            String C0 = rmc.C0();
            k01Var.Z1 = C0;
            if (C0 == null) {
                k01Var.Z1 = boc.j();
            }
            k01Var.E1 = false;
            k01Var.D1 = cm.M(12.0f);
            int i5 = j6c.U6;
            k01Var.n0(j6c.u0(i5, k01Var.K0));
            FrameLayout frameLayout = new FrameLayout(context);
            k01Var.S1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, j6c.u0(i5, k01Var.K0)), j6c.u0(i5, k01Var.K0), j6c.u0(i5, k01Var.K0)}));
            f71 f71Var = new f71(f6cVar2, context, true);
            f71Var.setRoundRadius(24);
            k01Var.T1 = f71Var;
            f71Var.setText(on6.M0(2131747437, null));
            FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = k01Var.v0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(f71Var, d);
            k01Var.b.addView(frameLayout, zdf.e(-1, -2, 80));
            int i8 = k01Var.v0;
            int M = cm.M(66.0f);
            bn9 bn9Var = k01Var.m1;
            bn9Var.setPadding(i8, 0, i8, M);
            bn9Var.setClipToPadding(false);
            bn9Var.y1();
            bn9Var.setOnItemClickListener(new k0(k01Var, f6cVar2, (byte) 23));
            pg3 pg3Var = new pg3();
            pg3Var.m = false;
            pg3Var.C = false;
            pg3Var.o(i83.h);
            pg3Var.n(350L);
            bn9Var.setItemAnimator(pg3Var);
            k01Var.d2.O(false);
            k01Var.U1 = subSequence;
            tdf.b(subSequence.toString(), new t6c((Object) k01Var, (byte) 8), new nhc((byte) 5), false);
            k01Var.X1 = new gz3(this, i3, selectionEnd);
            k01Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, kz3 kz3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        f6c f6cVar = this.d2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        ee eeVar = alertDialog$Builder2.a;
        eeVar.V = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final uu0 uu0Var = new uu0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        uu0Var.setTextSize(1, 18.0f);
        uu0Var.setText(str4);
        m7c.X(uu0Var, j6c.d5, f6cVar);
        uu0Var.setHintText(str2);
        m7c.l(uu0Var, 35, j6c.F6, f6cVar);
        uu0Var.setSingleLine(true);
        uu0Var.setFocusable(true);
        uu0Var.setTransformHintToHeader(true);
        m7c.F(uu0Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        uu0Var.setImeOptions(6);
        uu0Var.setBackgroundDrawable(null);
        uu0Var.requestFocus();
        uu0Var.setPadding(0, 0, 0, 0);
        m7c.C(uu0Var, j6c.fg, f6cVar);
        m7c.l(uu0Var, 36, j6c.gg, f6cVar);
        frameLayout.addView(uu0Var, zdf.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131747041, null));
        textView.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = j6c.i6;
        int u0 = j6c.u0(i2, f6cVar);
        m7c.X(textView, i2, f6cVar);
        int M = cm.M(6.0f);
        int p1 = j6c.p1(0.12f, u0);
        int p12 = j6c.p1(0.15f, u0);
        w2a g0 = j6c.g0(M, M, M, M, p1, p12, p12);
        i7c K = m7c.K(0.12f, i2);
        i7c K2 = m7c.K(0.15f, i2);
        textView.setBackground(g0);
        m7c.j(textView, g0, K, K2, f6cVar);
        nkf.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, zdf.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        bn7 bn7Var = new bn7(this, z, uu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new b0(this, uu0Var, bn7Var, (byte) 27));
        uu0Var.addTextChangedListener(new d7(bn7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                pj4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                uu0Var.setText(charSequence);
                uu0Var.setSelection(0, uu0Var.getText().length());
            }
        }
        bn7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(on6.M0(2131747437, null), new oa2(kz3Var, uu0Var, (byte) 29));
        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
        if (z2) {
            this.f2 = eeVar;
            eeVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    uu0 uu0Var2 = uu0Var;
                    switch (b) {
                        case 0:
                            uu0Var2.requestFocus();
                            cm.H3(uu0Var2);
                            return;
                        default:
                            uu0Var2.requestFocus();
                            cm.H3(uu0Var2);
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
                    uu0 uu0Var2 = uu0Var;
                    switch (b) {
                        case 0:
                            uu0Var2.requestFocus();
                            cm.H3(uu0Var2);
                            return;
                        default:
                            uu0Var2.requestFocus();
                            cm.H3(uu0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = cm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = cm.M(36.0f);
            uu0Var.setLayoutParams(marginLayoutParams);
        }
        uu0Var.setSelection(0, uu0Var.getText().length());
    }

    @Override
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            l47.f(new b5c(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            jz3 jz3Var = this.X1;
            if (jz3Var != null) {
                jz3Var.i();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        b5c[] b5cVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (b5c b5cVar : (b5c[]) text.getSpans(i2, min, b5c.class)) {
                a5c a5cVar = b5cVar.b;
                int i5 = a5cVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(b5cVar);
                    int spanEnd = text.getSpanEnd(b5cVar);
                    text.removeSpan(b5cVar);
                    if (spanStart < i2) {
                        text.setSpan(new b5c(new a5c(a5cVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new b5c(new a5c(a5cVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        a5c a5cVar2 = new a5c(a5cVar);
                        a5cVar2.a = i6;
                        text.setSpan(new b5c(a5cVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            jz3 jz3Var = this.X1;
            if (jz3Var != null) {
                jz3Var.i();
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
                b5c[] b5cVarArr = (b5c[]) text.getSpans(max, min, b5c.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < b5cVarArr.length; i7++) {
                            b5c b5cVar = b5cVarArr[i7];
                            int i8 = b5cVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(b5cVar);
                                int spanEnd = text.getSpanEnd(b5cVarArr[i7]);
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
            int u0 = j6c.u0(j6c.Dd, this.d2);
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
            pj4.g(e, true);
        }
        if (this.S1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + cm.M(1.0f), 1.0f, this.W1, canvas2);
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
            v4Var.b(new s4(2131296510, on6.M0(2131744786, null)));
            v4Var.b(new s4(2131296493, on6.M0(2131753658, null)));
            v4Var.b(new s4(2131296499, on6.M0(2131748772, null)));
            v4Var.b(new s4(2131296501, on6.M0(2131748025, null)));
            v4Var.b(new s4(2131296511, on6.M0(2131743957, null)));
            v4Var.b(new s4(2131296514, on6.M0(2131743411, null)));
            v4Var.b(new s4(2131296500, on6.M0(2131751703, null)));
            v4Var.b(new s4(2131296505, on6.M0(2131745943, null)));
            v4Var.b(new s4(2131296495, on6.M0(2131750544, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(51.0f));
            pj4.g(e, true);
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
                    this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + cm.M(0.5f);
                } catch (Exception e2) {
                    pj4.g(e2, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d13.a(primaryClip.getItemAt(0).getHtmlText()));
                    m14.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class);
                    if (cnVarArr != null) {
                        for (cn cnVar : cnVarArr) {
                            cnVar.applyFontMetrics(getPaint().getFontMetricsInt(), rm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    qh9[] qh9VarArr = (qh9[]) getText().getSpans(max, min, qh9.class);
                    if (qh9VarArr != null && qh9VarArr.length > 0) {
                        qh9[] qh9VarArr2 = (qh9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh9.class);
                        for (int i2 = 0; i2 < qh9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(qh9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(qh9VarArr2[i2].a);
                        }
                    } else {
                        rh9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    cm.g(getText().subSequence(max2, min2));
                    cm.X(getContext()).closeContextMenu();
                    ss4 ss4Var = this.c1;
                    if (ss4Var != null) {
                        ss4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    cm.g(getText().subSequence(max3, min3));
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
            pj4.g(th, true);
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

    public void setDelegate(jz3 jz3Var) {
        this.X1 = jz3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new y2c(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new fz3(new iz3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new fz3(new iz3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
