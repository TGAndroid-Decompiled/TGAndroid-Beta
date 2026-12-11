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
public class hw3 extends EditTextBoldCursor implements sp4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public ysb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public fw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final ewb a2;
    public int b2;
    public ce c2;
    public boolean d2;

    public hw3(Context context, ewb ewbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = ewbVar;
        int w0 = jwb.w0(jwb.Jd, ewbVar);
        this.b2 = w0;
        this.E = w0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(cvb cvbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        rx6.f(cvbVar, i, selectionEnd, getText(), this.X1);
        if (cvbVar == null) {
            Editable text = getText();
            for (im2 im2Var : (im2[]) text.getSpans(i, selectionEnd, im2.class)) {
                text.removeSpan(im2Var);
            }
            p99[] p99VarArr = (p99[]) text.getSpans(i, selectionEnd, p99.class);
            for (int i2 = 0; i2 < p99VarArr.length; i2++) {
                text.removeSpan(p99VarArr[i2]);
                text.removeSpan(p99VarArr[i2].s);
                sl slVar = p99VarArr[i2].w;
                if (slVar != null) {
                    text.removeSpan(slVar);
                }
            }
            if (p99VarArr.length > 0) {
                g(true);
            }
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
    }

    public mgc C(String str) {
        return new mgc(str, null);
    }

    public final void D() {
        int selectionEnd;
        int x0;
        int x02;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        Context context = getContext();
        gu3 gu3Var = new gu3(i, selectionEnd, this);
        uc ucVar = new uc((byte) 10);
        Pattern pattern = ck.a;
        if (context == null) {
            return;
        }
        ewb ewbVar = this.a2;
        int i2 = jwb.j5;
        if (ewbVar != null) {
            x0 = ewbVar.g(i2);
            x02 = ewbVar.g(jwb.h5);
            ewbVar.g(jwb.yj);
            ewbVar.g(jwb.Cj);
            ewbVar.g(jwb.E8);
            ewbVar.g(jwb.G8);
            ewbVar.g(jwb.i6);
            ewbVar.g(jwb.Hi);
            ewbVar.g(jwb.Di);
            ewbVar.g(jwb.Fi);
        } else {
            x0 = jwb.x0(null, i2, false);
            x02 = jwb.x0(null, jwb.h5, false);
            jwb.x0(null, jwb.yj, false);
            jwb.x0(null, jwb.Cj, false);
            jwb.x0(null, jwb.E8, false);
            jwb.x0(null, jwb.G8, false);
            jwb.x0(null, jwb.i6, false);
            jwb.x0(null, jwb.Hi, false);
            jwb.x0(null, jwb.Di, false);
            jwb.x0(null, jwb.Fi, false);
        }
        int i3 = x0;
        int i4 = x02;
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ox7 ox7Var = new ox7(context, ewbVar);
        ox7Var.setTextColor(i3);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(31);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new ug((byte) 14));
        ox7 ox7Var2 = new ox7(context, ewbVar);
        ox7Var2.setTextColor(i3);
        ox7Var2.setTextOffset(-am.M(10.0f));
        ox7Var2.setItemCount(5);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(239);
        ox7Var2.setValue(120);
        ox7Var2.setWrapSelectorWheel(false);
        ox7Var2.setFormatter(new ph(calendar, i5, (byte) 0));
        ox7 ox7Var3 = new ox7(context, ewbVar);
        ox7Var3.setContentDescriptionCallback(new ub((byte) 1));
        ox7Var3.setWrapSelectorWheel(true);
        ox7Var3.setAllItemsCount(24);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextColor(i3);
        ox7Var3.setTextOffset(am.M(10.0f));
        ox7Var3.setMinValue(0);
        ox7Var3.setMaxValue(23);
        ox7Var3.setFormatter(new ug((byte) 15));
        ox7 ox7Var4 = new ox7(context, ewbVar);
        ox7Var4.setContentDescriptionCallback(new ub((byte) 2));
        ox7Var4.setWrapSelectorWheel(true);
        ox7Var4.setAllItemsCount(60);
        ox7Var4.setItemCount(5);
        ox7Var4.setTextColor(i3);
        ox7Var4.setTextOffset(-am.M(10.0f));
        ox7Var4.setMinValue(0);
        ox7Var4.setMaxValue(59);
        ox7Var4.setValue(0);
        ox7Var4.setFormatter(new ug((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ox7Var4.setValue(calendar.get(12));
        ox7Var3.setValue(calendar.get(11));
        ox7Var.setValue(calendar.get(5));
        ox7Var2.setValue(calendar.get(2) + 120);
        ysb ysbVar = new ysb(jh6.a0(null, null, 2131742260, "", "").trim(), 16.0f, null);
        ysbVar.o(am.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar.a();
        ysbVar.l(1);
        ysbVar.m(i3);
        ysb ysbVar2 = new ysb(":", 18.0f, null);
        ysbVar2.o(am.M(100.0f));
        ysbVar2.a();
        ysbVar2.l(1);
        ysbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        dj djVar = new dj(context, ox7Var2, ox7Var, ox7Var3, ox7Var4);
        djVar.setOrientation(1);
        frameLayout.addView(djVar, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        djVar.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131745994, null));
        textView.setTextColor(i3);
        ku2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 11));
        h7 h7Var = new h7(context, ysbVar2, ox7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        djVar.addView(h7Var, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(ewbVar, context, true);
        qh qhVar = new qh(l61Var, ox7Var, ox7Var2, ox7Var3, ox7Var4);
        h7Var.addView(ox7Var, b1f.l(0.2f, 0, 270));
        h7Var.addView(ox7Var2, b1f.l(0.4f, 0, 270));
        h7Var.addView(ox7Var3, b1f.l(0.2f, 0, 270));
        h7Var.addView(ox7Var4, b1f.l(0.2f, 0, 270));
        ox7Var.setOnValueChangedListener(qhVar);
        ox7Var2.setOnValueChangedListener(qhVar);
        ox7Var3.setOnValueChangedListener(qhVar);
        ox7Var4.setOnValueChangedListener(qhVar);
        boolean[] zArr = {true};
        l61Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        l61Var.f();
        djVar.addView(l61Var, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        l61Var.setOnClickListener(new rh(zArr, ox7Var, ox7Var2, ox7Var3, ox7Var4, gu3Var, new int[1], xhdVar));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(ucVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.G(i4);
        ck.c(l61Var, ox7Var, ox7Var2, ox7Var3, ox7Var4);
    }

    public final void E(i92 i92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(jh6.M0(2131751703, null), jh6.M0(2131743491, null), "http://", true, this.d2, new n01(this, i, selectionEnd, i92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        ewb ewbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new cvb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new cvb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new cvb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new cvb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new cvb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new cvb(obj6, 0));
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
            int e = p99.e(getText(), i2, selectionEnd2, false);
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
                ewbVar = S.getResourceProvider();
            } else {
                ewbVar = null;
            }
            ?? wz0Var = new wz0(context, null, false, false, 2, ewbVar);
            ewb ewbVar2 = ewbVar;
            wz0Var.X1 = 1;
            wz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            wz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            wz0Var.b2 = true;
            wz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            wz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = jwb.G6;
            hxb.s(imageView, i4, ewbVar2, PorterDuff.Mode.SRC_ATOP);
            pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.w0(i4, wz0Var.H0)), 1, -1);
            dxb K = hxb.K(0.1f, i4);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, K, ewbVar2);
            wz0Var.k1.addView(imageView, b1f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            n7f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new zbc(wz0Var, (byte) 2));
            String C0 = xbc.C0();
            wz0Var.W1 = C0;
            if (C0 == null) {
                wz0Var.W1 = hdc.j();
            }
            wz0Var.B1 = false;
            wz0Var.A1 = am.M(12.0f);
            int i5 = jwb.a7;
            wz0Var.o0(jwb.w0(i5, wz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            wz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, jwb.w0(i5, wz0Var.H0)), jwb.w0(i5, wz0Var.H0), jwb.w0(i5, wz0Var.H0)}));
            l61 l61Var = new l61(ewbVar2, context, true);
            l61Var.setRoundRadius(24);
            wz0Var.Q1 = l61Var;
            l61Var.setText(jh6.M0(2131747489, null));
            FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = wz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(l61Var, d);
            wz0Var.b.addView(frameLayout, b1f.e(-1, -2, 80));
            int i8 = wz0Var.s0;
            int M = am.M(66.0f);
            ye9 ye9Var = wz0Var.j1;
            ye9Var.setPadding(i8, 0, i8, M);
            ye9Var.setClipToPadding(false);
            ye9Var.y1();
            ye9Var.setOnItemClickListener(new l0(wz0Var, ewbVar2, (byte) 23));
            he3 he3Var = new he3();
            he3Var.m = false;
            he3Var.C = false;
            he3Var.o(r63.h);
            he3Var.n(350L);
            ye9Var.setItemAnimator(he3Var);
            wz0Var.a2.O(false);
            wz0Var.R1 = subSequence;
            q0f.b(subSequence.toString(), new cyb(wz0Var, (byte) 4), new xpb((byte) 25), false);
            wz0Var.U1 = new cw3(this, i3, selectionEnd);
            wz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, gw3 gw3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        ewb ewbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        ce ceVar = alertDialog$Builder2.a;
        ceVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final gu0 gu0Var = new gu0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setText(str4);
        hxb.X(gu0Var, jwb.j5, ewbVar);
        gu0Var.setHintText(str2);
        hxb.l(gu0Var, 35, jwb.L6, ewbVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        hxb.F(gu0Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        hxb.C(gu0Var, jwb.lg, ewbVar);
        hxb.l(gu0Var, 36, jwb.mg, ewbVar);
        frameLayout.addView(gu0Var, b1f.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131747093, null));
        textView.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = jwb.o6;
        int w0 = jwb.w0(i2, ewbVar);
        hxb.X(textView, i2, ewbVar);
        int M = am.M(6.0f);
        int r1 = jwb.r1(0.12f, w0);
        int r12 = jwb.r1(0.15f, w0);
        pg0 i0 = jwb.i0(M, M, M, M, r1, r12, r12);
        dxb K = hxb.K(0.12f, i2);
        dxb K2 = hxb.K(0.15f, i2);
        textView.setBackground(i0);
        hxb.j(textView, i0, K, K2, ewbVar);
        n7f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, b1f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ig7 ig7Var = new ig7(this, z, gu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, ig7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(ig7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                lf4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        ig7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(jh6.M0(2131747489, null), new l92(gw3Var, gu0Var, (byte) 28));
        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
        if (z2) {
            this.c2 = ceVar;
            ceVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b) {
                        case 0:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            return;
                    }
                }
            });
            this.c2.r(250L);
        } else {
            alertDialog$Builder2.o().setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b) {
                        case 0:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = am.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = am.M(36.0f);
            gu0Var.setLayoutParams(marginLayoutParams);
        }
        gu0Var.setSelection(0, gu0Var.getText().length());
    }

    @Override
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            rx6.f(new cvb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            fw3 fw3Var = this.U1;
            if (fw3Var != null) {
                fw3Var.l();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        cvb[] cvbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (cvb cvbVar : (cvb[]) text.getSpans(i2, min, cvb.class)) {
                bvb bvbVar = cvbVar.b;
                int i5 = bvbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(cvbVar);
                    int spanEnd = text.getSpanEnd(cvbVar);
                    text.removeSpan(cvbVar);
                    if (spanStart < i2) {
                        text.setSpan(new cvb(new bvb(bvbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new cvb(new bvb(bvbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        bvb bvbVar2 = new bvb(bvbVar);
                        bvbVar2.a = i6;
                        text.setSpan(new cvb(bvbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            fw3 fw3Var = this.U1;
            if (fw3Var != null) {
                fw3Var.l();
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
                cvb[] cvbVarArr = (cvb[]) text.getSpans(max, min, cvb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < cvbVarArr.length; i7++) {
                            cvb cvbVar = cvbVarArr[i7];
                            int i8 = cvbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(cvbVar);
                                int spanEnd = text.getSpanEnd(cvbVarArr[i7]);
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
            int w0 = jwb.w0(jwb.Jd, this.a2);
            this.b2 = w0;
            this.E = w0;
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
            lf4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + am.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(2131296510, jh6.M0(2131744838, null)));
            v4Var.b(new s4(2131296493, jh6.M0(2131753658, null)));
            v4Var.b(new s4(2131296499, jh6.M0(2131748817, null)));
            v4Var.b(new s4(2131296501, jh6.M0(2131748077, null)));
            v4Var.b(new s4(2131296511, jh6.M0(2131744009, null)));
            v4Var.b(new s4(2131296514, jh6.M0(2131743463, null)));
            v4Var.b(new s4(2131296500, jh6.M0(2131751703, null)));
            v4Var.b(new s4(2131296505, jh6.M0(2131745995, null)));
            v4Var.b(new s4(2131296495, jh6.M0(2131750544, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(51.0f));
            lf4.g(e, true);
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
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + am.M(0.5f);
                } catch (Exception e3) {
                    lf4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    ay3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    an[] anVarArr = (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class);
                    if (anVarArr != null) {
                        for (an anVar : anVarArr) {
                            anVar.applyFontMetrics(getPaint().getFontMetricsInt(), pm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    o99[] o99VarArr = (o99[]) getText().getSpans(max, min, o99.class);
                    if (o99VarArr != null && o99VarArr.length > 0) {
                        o99[] o99VarArr2 = (o99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), o99.class);
                        for (int i2 = 0; i2 < o99VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(o99VarArr2[i2]);
                            spannableStringBuilder.removeSpan(o99VarArr2[i2].a);
                        }
                    } else {
                        p99.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    am.g(getText().subSequence(max2, min2));
                    am.X(getContext()).closeContextMenu();
                    jo4 jo4Var = this.Z0;
                    if (jo4Var != null) {
                        jo4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    am.g(getText().subSequence(max3, min3));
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
            lf4.g(th, true);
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

    public void setDelegate(fw3 fw3Var) {
        this.U1 = fw3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new ysb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new bw3(new ew3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new bw3(new ew3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
