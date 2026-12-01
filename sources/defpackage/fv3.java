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
public class fv3 extends EditTextBoldCursor implements jo4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public upb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public dv3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final atb a2;
    public int b2;
    public hd c2;
    public boolean d2;

    public fv3(Context context, atb atbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = atbVar;
        int v0 = etb.v0(etb.Jd, atbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(xrb xrbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        nv6.f(xrbVar, i, selectionEnd, getText(), this.X1);
        if (xrbVar == null) {
            Editable text = getText();
            for (ml2 ml2Var : (ml2[]) text.getSpans(i, selectionEnd, ml2.class)) {
                text.removeSpan(ml2Var);
            }
            j69[] j69VarArr = (j69[]) text.getSpans(i, selectionEnd, j69.class);
            for (int i2 = 0; i2 < j69VarArr.length; i2++) {
                text.removeSpan(j69VarArr[i2]);
                text.removeSpan(j69VarArr[i2].s);
                yk ykVar = j69VarArr[i2].w;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
            }
            if (j69VarArr.length > 0) {
                g(true);
            }
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
    }

    public ndc B(String str) {
        return new ndc(str, null);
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
        et3 et3Var = new et3(i, selectionEnd, this);
        jc jcVar = new jc((byte) 10);
        Pattern pattern = ij.a;
        if (context == null) {
            return;
        }
        atb atbVar = this.a2;
        int i2 = etb.j5;
        if (atbVar != null) {
            w0 = atbVar.g(i2);
            w02 = atbVar.g(etb.h5);
            atbVar.g(etb.Aj);
            atbVar.g(etb.Ej);
            atbVar.g(etb.E8);
            atbVar.g(etb.G8);
            atbVar.g(etb.i6);
            atbVar.g(etb.Ji);
            atbVar.g(etb.Fi);
            atbVar.g(etb.Hi);
        } else {
            w0 = etb.w0(null, i2, false);
            w02 = etb.w0(null, etb.h5, false);
            etb.w0(null, etb.Aj, false);
            etb.w0(null, etb.Ej, false);
            etb.w0(null, etb.E8, false);
            etb.w0(null, etb.G8, false);
            etb.w0(null, etb.i6, false);
            etb.w0(null, etb.Ji, false);
            etb.w0(null, etb.Fi, false);
            etb.w0(null, etb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        pu7 pu7Var = new pu7(context, atbVar);
        pu7Var.setTextColor(i3);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(31);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new ag((byte) 14));
        pu7 pu7Var2 = new pu7(context, atbVar);
        pu7Var2.setTextColor(i3);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        pu7Var2.setItemCount(5);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(239);
        pu7Var2.setValue(120);
        pu7Var2.setWrapSelectorWheel(false);
        pu7Var2.setFormatter(new vg(calendar, i5, (byte) 0));
        pu7 pu7Var3 = new pu7(context, atbVar);
        pu7Var3.setContentDescriptionCallback(new rb((byte) 1));
        pu7Var3.setWrapSelectorWheel(true);
        pu7Var3.setAllItemsCount(24);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextColor(i3);
        pu7Var3.setTextOffset(gl.M(10.0f));
        pu7Var3.setMinValue(0);
        pu7Var3.setMaxValue(23);
        pu7Var3.setFormatter(new ag((byte) 15));
        pu7 pu7Var4 = new pu7(context, atbVar);
        pu7Var4.setContentDescriptionCallback(new rb((byte) 2));
        pu7Var4.setWrapSelectorWheel(true);
        pu7Var4.setAllItemsCount(60);
        pu7Var4.setItemCount(5);
        pu7Var4.setTextColor(i3);
        pu7Var4.setTextOffset(-gl.M(10.0f));
        pu7Var4.setMinValue(0);
        pu7Var4.setMaxValue(59);
        pu7Var4.setValue(0);
        pu7Var4.setFormatter(new ag((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        pu7Var4.setValue(calendar.get(12));
        pu7Var3.setValue(calendar.get(11));
        pu7Var.setValue(calendar.get(5));
        pu7Var2.setValue(calendar.get(2) + 120);
        upb upbVar = new upb(ue6.a0(null, null, 2131742331, "", "").trim(), 16.0f, null);
        upbVar.o(gl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        upbVar.a();
        upbVar.l(1);
        upbVar.m(i3);
        upb upbVar2 = new upb(":", 18.0f, null);
        upbVar2.o(gl.M(100.0f));
        upbVar2.a();
        upbVar2.l(1);
        upbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ji jiVar = new ji(context, pu7Var2, pu7Var, pu7Var3, pu7Var4);
        jiVar.setOrientation(1);
        frameLayout.addView(jiVar, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jiVar.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131746053, null));
        textView.setTextColor(i3);
        et2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, upbVar2, pu7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        jiVar.addView(f7Var, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(atbVar, context, true);
        wg wgVar = new wg(o51Var, pu7Var, pu7Var2, pu7Var3, pu7Var4);
        f7Var.addView(pu7Var, vxe.l(0.2f, 0, 270));
        f7Var.addView(pu7Var2, vxe.l(0.4f, 0, 270));
        f7Var.addView(pu7Var3, vxe.l(0.2f, 0, 270));
        f7Var.addView(pu7Var4, vxe.l(0.2f, 0, 270));
        pu7Var.setOnValueChangedListener(wgVar);
        pu7Var2.setOnValueChangedListener(wgVar);
        pu7Var3.setOnValueChangedListener(wgVar);
        pu7Var4.setOnValueChangedListener(wgVar);
        boolean[] zArr = {true};
        o51Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        o51Var.f();
        jiVar.addView(o51Var, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        o51Var.setOnClickListener(new xg(zArr, pu7Var, pu7Var2, pu7Var3, pu7Var4, et3Var, new int[1], sedVar));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = frameLayout;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 4));
        yx0Var.o0(i4);
        yx0Var.H(i4);
        ij.c(o51Var, pu7Var, pu7Var2, pu7Var3, pu7Var4);
    }

    public final void D(o82 o82Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        I(ue6.M0(2131751701, null), ue6.M0(2131743562, null), "http://", true, this.d2, new qz0(this, i, selectionEnd, o82Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        atb atbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            A(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            A(new xrb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            A(new xrb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            A(new xrb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            D(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            A(new xrb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            A(new xrb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            A(new xrb(obj6, 0));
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
            int e = j69.e(getText(), i2, selectionEnd2, false);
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
                atbVar = S.getResourceProvider();
            } else {
                atbVar = null;
            }
            ?? zy0Var = new zy0(context, null, false, false, 2, atbVar);
            atb atbVar2 = atbVar;
            zy0Var.X1 = 1;
            zy0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            zy0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            zy0Var.b2 = true;
            zy0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            zy0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = etb.G6;
            cub.s(imageView, i4, atbVar2, PorterDuff.Mode.SRC_ATOP);
            rf0 f0 = etb.f0(etb.p1(0.1f, etb.v0(i4, zy0Var.H0)), 1, -1);
            ytb K = cub.K(0.1f, i4);
            imageView.setBackground(f0);
            cub.j(imageView, f0, null, K, atbVar2);
            zy0Var.k1.addView(imageView, vxe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            g4f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new y8c(zy0Var, (byte) 2));
            String B0 = w8c.B0();
            zy0Var.W1 = B0;
            if (B0 == null) {
                zy0Var.W1 = gac.i();
            }
            zy0Var.B1 = false;
            zy0Var.A1 = gl.M(12.0f);
            int i5 = etb.a7;
            zy0Var.o0(etb.v0(i5, zy0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            zy0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, etb.v0(i5, zy0Var.H0)), etb.v0(i5, zy0Var.H0), etb.v0(i5, zy0Var.H0)}));
            o51 o51Var = new o51(atbVar2, context, true);
            o51Var.setRoundRadius(24);
            zy0Var.Q1 = o51Var;
            o51Var.setText(ue6.M0(2131747548, null));
            FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = zy0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(o51Var, d);
            zy0Var.b.addView(frameLayout, vxe.e(-1, -2, 80));
            int i8 = zy0Var.s0;
            int M = gl.M(66.0f);
            ub9 ub9Var = zy0Var.j1;
            ub9Var.setPadding(i8, 0, i8, M);
            ub9Var.setClipToPadding(false);
            ub9Var.x1();
            ub9Var.setOnItemClickListener(new l0(zy0Var, atbVar2, (byte) 23));
            fd3 fd3Var = new fd3();
            fd3Var.m = false;
            fd3Var.C = false;
            fd3Var.o(q53.h);
            fd3Var.n(350L);
            ub9Var.setItemAnimator(fd3Var);
            zy0Var.a2.O(false);
            zy0Var.R1 = subSequence;
            mxe.b(subSequence.toString(), new lyb(zy0Var, (byte) 2), new rmb((byte) 19), false);
            zy0Var.U1 = new av3(this, i3, selectionEnd);
            zy0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void I(String str, String str2, String str3, boolean z, boolean z2, ev3 ev3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        atb atbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final jt0 jt0Var = new jt0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        jt0Var.setTextSize(1, 18.0f);
        jt0Var.setText(str4);
        cub.X(jt0Var, etb.j5, atbVar);
        jt0Var.setHintText(str2);
        cub.l(jt0Var, 35, etb.L6, atbVar);
        jt0Var.setSingleLine(true);
        jt0Var.setFocusable(true);
        jt0Var.setTransformHintToHeader(true);
        cub.F(jt0Var, etb.k6, etb.l6, etb.p7, atbVar);
        jt0Var.setImeOptions(6);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.requestFocus();
        jt0Var.setPadding(0, 0, 0, 0);
        cub.C(jt0Var, etb.lg, atbVar);
        cub.l(jt0Var, 36, etb.mg, atbVar);
        frameLayout.addView(jt0Var, vxe.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131747152, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = etb.o6;
        int v0 = etb.v0(i2, atbVar);
        cub.X(textView, i2, atbVar);
        int M = gl.M(6.0f);
        int p1 = etb.p1(0.12f, v0);
        int p12 = etb.p1(0.15f, v0);
        rf0 i0 = etb.i0(M, M, M, M, p1, p12, p12);
        ytb K = cub.K(0.12f, i2);
        ytb K2 = cub.K(0.15f, i2);
        textView.setBackground(i0);
        cub.j(textView, i0, K, K2, atbVar);
        g4f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, vxe.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ge7 ge7Var = new ge7(this, z, jt0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, jt0Var, ge7Var, (byte) 27));
        jt0Var.addTextChangedListener(new b7(ge7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                zd4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                jt0Var.setText(charSequence);
                jt0Var.setSelection(0, jt0Var.getText().length());
            }
        }
        ge7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(ue6.M0(2131747548, null), new r82(ev3Var, jt0Var, (byte) 28));
        alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = hdVar;
            hdVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    jt0 jt0Var2 = jt0Var;
                    switch (b) {
                        case 0:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            return;
                        default:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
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
                    jt0 jt0Var2 = jt0Var;
                    switch (b) {
                        case 0:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            return;
                        default:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jt0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = gl.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = gl.M(36.0f);
            jt0Var.setLayoutParams(marginLayoutParams);
        }
        jt0Var.setSelection(0, jt0Var.getText().length());
    }

    @Override
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            nv6.f(new xrb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            dv3 dv3Var = this.U1;
            if (dv3Var != null) {
                dv3Var.p();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        xrb[] xrbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (xrb xrbVar : (xrb[]) text.getSpans(i2, min, xrb.class)) {
                wrb wrbVar = xrbVar.b;
                int i5 = wrbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(xrbVar);
                    int spanEnd = text.getSpanEnd(xrbVar);
                    text.removeSpan(xrbVar);
                    if (spanStart < i2) {
                        text.setSpan(new xrb(new wrb(wrbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new xrb(new wrb(wrbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        wrb wrbVar2 = new wrb(wrbVar);
                        wrbVar2.a = i6;
                        text.setSpan(new xrb(wrbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            dv3 dv3Var = this.U1;
            if (dv3Var != null) {
                dv3Var.p();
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
                xrb[] xrbVarArr = (xrb[]) text.getSpans(max, min, xrb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < xrbVarArr.length; i7++) {
                            xrb xrbVar = xrbVarArr[i7];
                            int i8 = xrbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(xrbVar);
                                int spanEnd = text.getSpanEnd(xrbVarArr[i7]);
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
            int v0 = etb.v0(etb.Jd, this.a2);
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
            zd4.g(e, true);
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
            v4Var.b(new s4(2131296510, ue6.M0(2131744909, null)));
            v4Var.b(new s4(2131296493, ue6.M0(2131753656, null)));
            v4Var.b(new s4(2131296499, ue6.M0(2131748833, null)));
            v4Var.b(new s4(2131296501, ue6.M0(2131748096, null)));
            v4Var.b(new s4(2131296511, ue6.M0(2131744080, null)));
            v4Var.b(new s4(2131296514, ue6.M0(2131743534, null)));
            v4Var.b(new s4(2131296500, ue6.M0(2131751701, null)));
            v4Var.b(new s4(2131296505, ue6.M0(2131746054, null)));
            v4Var.b(new s4(2131296495, ue6.M0(2131750542, null)));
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
            zd4.g(e, true);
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
                    zd4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ly2.a(primaryClip.getItemAt(0).getHtmlText()));
                    yw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                    if (gmVarArr != null) {
                        for (gm gmVar : gmVarArr) {
                            gmVar.applyFontMetrics(getPaint().getFontMetricsInt(), vl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    i69[] i69VarArr = (i69[]) getText().getSpans(max, min, i69.class);
                    if (i69VarArr != null && i69VarArr.length > 0) {
                        i69[] i69VarArr2 = (i69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), i69.class);
                        for (int i2 = 0; i2 < i69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(i69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(i69VarArr2[i2].a);
                        }
                    } else {
                        j69.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max2, min2));
                    gl.X(getContext()).closeContextMenu();
                    an4 an4Var = this.Z0;
                    if (an4Var != null) {
                        an4Var.finish();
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
            zd4.g(th, true);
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

    public void setDelegate(dv3 dv3Var) {
        this.U1 = dv3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new upb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new zu3(new cv3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new zu3(new cv3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}
