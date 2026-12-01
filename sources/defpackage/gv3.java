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
public class gv3 extends EditTextBoldCursor implements ko4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public spb P1;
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
    public final ysb a2;
    public int b2;
    public hd c2;
    public boolean d2;

    public gv3(Context context, ysb ysbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = ysbVar;
        int v0 = ctb.v0(ctb.Jd, ysbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(vrb vrbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        ov6.f(vrbVar, i, selectionEnd, getText(), this.X1);
        if (vrbVar == null) {
            Editable text = getText();
            for (ml2 ml2Var : (ml2[]) text.getSpans(i, selectionEnd, ml2.class)) {
                text.removeSpan(ml2Var);
            }
            h69[] h69VarArr = (h69[]) text.getSpans(i, selectionEnd, h69.class);
            for (int i2 = 0; i2 < h69VarArr.length; i2++) {
                text.removeSpan(h69VarArr[i2]);
                text.removeSpan(h69VarArr[i2].s);
                yk ykVar = h69VarArr[i2].w;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
            }
            if (h69VarArr.length > 0) {
                g(true);
            }
        }
        ev3 ev3Var = this.U1;
        if (ev3Var != null) {
            ev3Var.e();
        }
    }

    public ldc B(String str) {
        return new ldc(str, null);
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
        jc jcVar = new jc((byte) 10);
        Pattern pattern = ij.a;
        if (context == null) {
            return;
        }
        ysb ysbVar = this.a2;
        int i2 = ctb.j5;
        if (ysbVar != null) {
            w0 = ysbVar.g(i2);
            w02 = ysbVar.g(ctb.h5);
            ysbVar.g(ctb.Aj);
            ysbVar.g(ctb.Ej);
            ysbVar.g(ctb.E8);
            ysbVar.g(ctb.G8);
            ysbVar.g(ctb.i6);
            ysbVar.g(ctb.Ji);
            ysbVar.g(ctb.Fi);
            ysbVar.g(ctb.Hi);
        } else {
            w0 = ctb.w0(null, i2, false);
            w02 = ctb.w0(null, ctb.h5, false);
            ctb.w0(null, ctb.Aj, false);
            ctb.w0(null, ctb.Ej, false);
            ctb.w0(null, ctb.E8, false);
            ctb.w0(null, ctb.G8, false);
            ctb.w0(null, ctb.i6, false);
            ctb.w0(null, ctb.Ji, false);
            ctb.w0(null, ctb.Fi, false);
            ctb.w0(null, ctb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        red redVar = new red(context, ysbVar);
        ((yx0) redVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ou7 ou7Var = new ou7(context, ysbVar);
        ou7Var.setTextColor(i3);
        ou7Var.setTextOffset(gl.M(10.0f));
        ou7Var.setItemCount(5);
        ou7Var.setMinValue(1);
        ou7Var.setMaxValue(31);
        ou7Var.setWrapSelectorWheel(false);
        ou7Var.setFormatter(new ag((byte) 14));
        ou7 ou7Var2 = new ou7(context, ysbVar);
        ou7Var2.setTextColor(i3);
        ou7Var2.setTextOffset(-gl.M(10.0f));
        ou7Var2.setItemCount(5);
        ou7Var2.setMinValue(0);
        ou7Var2.setMaxValue(239);
        ou7Var2.setValue(120);
        ou7Var2.setWrapSelectorWheel(false);
        ou7Var2.setFormatter(new vg(calendar, i5, (byte) 0));
        ou7 ou7Var3 = new ou7(context, ysbVar);
        ou7Var3.setContentDescriptionCallback(new rb((byte) 1));
        ou7Var3.setWrapSelectorWheel(true);
        ou7Var3.setAllItemsCount(24);
        ou7Var3.setItemCount(5);
        ou7Var3.setTextColor(i3);
        ou7Var3.setTextOffset(gl.M(10.0f));
        ou7Var3.setMinValue(0);
        ou7Var3.setMaxValue(23);
        ou7Var3.setFormatter(new ag((byte) 15));
        ou7 ou7Var4 = new ou7(context, ysbVar);
        ou7Var4.setContentDescriptionCallback(new rb((byte) 2));
        ou7Var4.setWrapSelectorWheel(true);
        ou7Var4.setAllItemsCount(60);
        ou7Var4.setItemCount(5);
        ou7Var4.setTextColor(i3);
        ou7Var4.setTextOffset(-gl.M(10.0f));
        ou7Var4.setMinValue(0);
        ou7Var4.setMaxValue(59);
        ou7Var4.setValue(0);
        ou7Var4.setFormatter(new ag((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ou7Var4.setValue(calendar.get(12));
        ou7Var3.setValue(calendar.get(11));
        ou7Var.setValue(calendar.get(5));
        ou7Var2.setValue(calendar.get(2) + 120);
        spb spbVar = new spb(ve6.a0(null, null, 2131742333, "", "").trim(), 16.0f, null);
        spbVar.o(gl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        spbVar.a();
        spbVar.l(1);
        spbVar.m(i3);
        spb spbVar2 = new spb(":", 18.0f, null);
        spbVar2.o(gl.M(100.0f));
        spbVar2.a();
        spbVar2.l(1);
        spbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ji jiVar = new ji(context, ou7Var2, ou7Var, ou7Var3, ou7Var4);
        jiVar.setOrientation(1);
        frameLayout.addView(jiVar, uxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jiVar.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131746055, null));
        textView.setTextColor(i3);
        et2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, spbVar2, ou7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        jiVar.addView(f7Var, uxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(ysbVar, context, true);
        wg wgVar = new wg(o51Var, ou7Var, ou7Var2, ou7Var3, ou7Var4);
        f7Var.addView(ou7Var, uxe.l(0.2f, 0, 270));
        f7Var.addView(ou7Var2, uxe.l(0.4f, 0, 270));
        f7Var.addView(ou7Var3, uxe.l(0.2f, 0, 270));
        f7Var.addView(ou7Var4, uxe.l(0.2f, 0, 270));
        ou7Var.setOnValueChangedListener(wgVar);
        ou7Var2.setOnValueChangedListener(wgVar);
        ou7Var3.setOnValueChangedListener(wgVar);
        ou7Var4.setOnValueChangedListener(wgVar);
        boolean[] zArr = {true};
        o51Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        o51Var.f();
        jiVar.addView(o51Var, uxe.t(-1, 48, 83, 16, 15, 16, 16));
        o51Var.setOnClickListener(new xg(zArr, ou7Var, ou7Var2, ou7Var3, ou7Var4, ft3Var, new int[1], redVar));
        yx0 yx0Var = (yx0) redVar.a;
        yx0Var.N = frameLayout;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 4));
        yx0Var.o0(i4);
        yx0Var.H(i4);
        ij.c(o51Var, ou7Var, ou7Var2, ou7Var3, ou7Var4);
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
        I(ve6.M0(2131751701, null), ve6.M0(2131743564, null), "http://", true, this.d2, new qz0(this, i, selectionEnd, o82Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        ysb ysbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            A(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            A(new vrb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            A(new vrb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            A(new vrb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            D(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            A(new vrb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            A(new vrb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            A(new vrb(obj6, 0));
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
            int e = h69.e(getText(), i2, selectionEnd2, false);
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
                ysbVar = S.getResourceProvider();
            } else {
                ysbVar = null;
            }
            ?? zy0Var = new zy0(context, null, false, false, 2, ysbVar);
            ysb ysbVar2 = ysbVar;
            zy0Var.X1 = 1;
            zy0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            zy0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            zy0Var.b2 = true;
            zy0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            zy0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = ctb.G6;
            aub.s(imageView, i4, ysbVar2, PorterDuff.Mode.SRC_ATOP);
            rf0 f0 = ctb.f0(ctb.p1(0.1f, ctb.v0(i4, zy0Var.H0)), 1, -1);
            wtb K = aub.K(0.1f, i4);
            imageView.setBackground(f0);
            aub.j(imageView, f0, null, K, ysbVar2);
            zy0Var.k1.addView(imageView, uxe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            f4f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new w8c(zy0Var, (byte) 2));
            String B0 = u8c.B0();
            zy0Var.W1 = B0;
            if (B0 == null) {
                zy0Var.W1 = dac.i();
            }
            zy0Var.B1 = false;
            zy0Var.A1 = gl.M(12.0f);
            int i5 = ctb.a7;
            zy0Var.o0(ctb.v0(i5, zy0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            zy0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, ctb.v0(i5, zy0Var.H0)), ctb.v0(i5, zy0Var.H0), ctb.v0(i5, zy0Var.H0)}));
            o51 o51Var = new o51(ysbVar2, context, true);
            o51Var.setRoundRadius(24);
            zy0Var.Q1 = o51Var;
            o51Var.setText(ve6.M0(2131747550, null));
            FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = zy0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(o51Var, d);
            zy0Var.b.addView(frameLayout, uxe.e(-1, -2, 80));
            int i8 = zy0Var.s0;
            int M = gl.M(66.0f);
            tb9 tb9Var = zy0Var.j1;
            tb9Var.setPadding(i8, 0, i8, M);
            tb9Var.setClipToPadding(false);
            tb9Var.x1();
            tb9Var.setOnItemClickListener(new l0(zy0Var, ysbVar2, (byte) 23));
            fd3 fd3Var = new fd3();
            fd3Var.m = false;
            fd3Var.C = false;
            fd3Var.o(q53.h);
            fd3Var.n(350L);
            tb9Var.setItemAnimator(fd3Var);
            zy0Var.a2.O(false);
            zy0Var.R1 = subSequence;
            lxe.b(subSequence.toString(), new yxb(zy0Var, (byte) 3), new qmb((byte) 19), false);
            zy0Var.U1 = new bv3(this, i3, selectionEnd);
            zy0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void I(String str, String str2, String str3, boolean z, boolean z2, fv3 fv3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        ysb ysbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, getContext());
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
        aub.X(jt0Var, ctb.j5, ysbVar);
        jt0Var.setHintText(str2);
        aub.l(jt0Var, 35, ctb.L6, ysbVar);
        jt0Var.setSingleLine(true);
        jt0Var.setFocusable(true);
        jt0Var.setTransformHintToHeader(true);
        aub.F(jt0Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        jt0Var.setImeOptions(6);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.requestFocus();
        jt0Var.setPadding(0, 0, 0, 0);
        aub.C(jt0Var, ctb.lg, ysbVar);
        aub.l(jt0Var, 36, ctb.mg, ysbVar);
        frameLayout.addView(jt0Var, uxe.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = ctb.o6;
        int v0 = ctb.v0(i2, ysbVar);
        aub.X(textView, i2, ysbVar);
        int M = gl.M(6.0f);
        int p1 = ctb.p1(0.12f, v0);
        int p12 = ctb.p1(0.15f, v0);
        rf0 i0 = ctb.i0(M, M, M, M, p1, p12, p12);
        wtb K = aub.K(0.12f, i2);
        wtb K2 = aub.K(0.15f, i2);
        textView.setBackground(i0);
        aub.j(textView, i0, K, K2, ysbVar);
        f4f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, uxe.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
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
                ae4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                jt0Var.setText(charSequence);
                jt0Var.setSelection(0, jt0Var.getText().length());
            }
        }
        ge7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(ve6.M0(2131747550, null), new r82(fv3Var, jt0Var, (byte) 28));
        alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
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
            ov6.f(new vrb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.e();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        vrb[] vrbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (vrb vrbVar : (vrb[]) text.getSpans(i2, min, vrb.class)) {
                urb urbVar = vrbVar.b;
                int i5 = urbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(vrbVar);
                    int spanEnd = text.getSpanEnd(vrbVar);
                    text.removeSpan(vrbVar);
                    if (spanStart < i2) {
                        text.setSpan(new vrb(new urb(urbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new vrb(new urb(urbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        urb urbVar2 = new urb(urbVar);
                        urbVar2.a = i6;
                        text.setSpan(new vrb(urbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.e();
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
                vrb[] vrbVarArr = (vrb[]) text.getSpans(max, min, vrb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < vrbVarArr.length; i7++) {
                            vrb vrbVar = vrbVarArr[i7];
                            int i8 = vrbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(vrbVar);
                                int spanEnd = text.getSpanEnd(vrbVarArr[i7]);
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
            int v0 = ctb.v0(ctb.Jd, this.a2);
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
            ae4.g(e, true);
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
            v4Var.b(new s4(2131296510, ve6.M0(2131744911, null)));
            v4Var.b(new s4(2131296493, ve6.M0(2131753656, null)));
            v4Var.b(new s4(2131296499, ve6.M0(2131748833, null)));
            v4Var.b(new s4(2131296501, ve6.M0(2131748096, null)));
            v4Var.b(new s4(2131296511, ve6.M0(2131744082, null)));
            v4Var.b(new s4(2131296514, ve6.M0(2131743536, null)));
            v4Var.b(new s4(2131296500, ve6.M0(2131751701, null)));
            v4Var.b(new s4(2131296505, ve6.M0(2131746056, null)));
            v4Var.b(new s4(2131296495, ve6.M0(2131750542, null)));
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
            ae4.g(e, true);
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
                    ae4.g(e3, true);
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
                    zw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                    if (gmVarArr != null) {
                        for (gm gmVar : gmVarArr) {
                            gmVar.applyFontMetrics(getPaint().getFontMetricsInt(), vl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    g69[] g69VarArr = (g69[]) getText().getSpans(max, min, g69.class);
                    if (g69VarArr != null && g69VarArr.length > 0) {
                        g69[] g69VarArr2 = (g69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), g69.class);
                        for (int i2 = 0; i2 < g69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(g69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(g69VarArr2[i2].a);
                        }
                    } else {
                        h69.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max2, min2));
                    gl.X(getContext()).closeContextMenu();
                    bn4 bn4Var = this.Z0;
                    if (bn4Var != null) {
                        bn4Var.finish();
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
            ae4.g(th, true);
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
        this.P1 = new spb(charSequence, 16.0f, getTypeface());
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
