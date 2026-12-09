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
public class jw3 extends EditTextBoldCursor implements up4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public dtb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public hw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final iwb a2;
    public int b2;
    public de c2;
    public boolean d2;

    public jw3(Context context, iwb iwbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = iwbVar;
        int w0 = nwb.w0(nwb.Jd, iwbVar);
        this.b2 = w0;
        this.E = w0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(gvb gvbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        dy6.f(gvbVar, i, selectionEnd, getText(), this.X1);
        if (gvbVar == null) {
            Editable text = getText();
            for (im2 im2Var : (im2[]) text.getSpans(i, selectionEnd, im2.class)) {
                text.removeSpan(im2Var);
            }
            y99[] y99VarArr = (y99[]) text.getSpans(i, selectionEnd, y99.class);
            for (int i2 = 0; i2 < y99VarArr.length; i2++) {
                text.removeSpan(y99VarArr[i2]);
                text.removeSpan(y99VarArr[i2].s);
                tl tlVar = y99VarArr[i2].w;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
            }
            if (y99VarArr.length > 0) {
                g(true);
            }
        }
        hw3 hw3Var = this.U1;
        if (hw3Var != null) {
            hw3Var.o();
        }
    }

    public ygc C(String str) {
        return new ygc(str, null);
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
        iu3 iu3Var = new iu3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = dk.a;
        if (context == null) {
            return;
        }
        iwb iwbVar = this.a2;
        int i2 = nwb.j5;
        if (iwbVar != null) {
            x0 = iwbVar.g(i2);
            x02 = iwbVar.g(nwb.h5);
            iwbVar.g(nwb.yj);
            iwbVar.g(nwb.Cj);
            iwbVar.g(nwb.E8);
            iwbVar.g(nwb.G8);
            iwbVar.g(nwb.i6);
            iwbVar.g(nwb.Hi);
            iwbVar.g(nwb.Di);
            iwbVar.g(nwb.Fi);
        } else {
            x0 = nwb.x0(null, i2, false);
            x02 = nwb.x0(null, nwb.h5, false);
            nwb.x0(null, nwb.yj, false);
            nwb.x0(null, nwb.Cj, false);
            nwb.x0(null, nwb.E8, false);
            nwb.x0(null, nwb.G8, false);
            nwb.x0(null, nwb.i6, false);
            nwb.x0(null, nwb.Hi, false);
            nwb.x0(null, nwb.Di, false);
            nwb.x0(null, nwb.Fi, false);
        }
        int i3 = x0;
        int i4 = x02;
        oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        by7 by7Var = new by7(context, iwbVar);
        by7Var.setTextColor(i3);
        by7Var.setTextOffset(bm.M(10.0f));
        by7Var.setItemCount(5);
        by7Var.setMinValue(1);
        by7Var.setMaxValue(31);
        by7Var.setWrapSelectorWheel(false);
        by7Var.setFormatter(new vg((byte) 14));
        by7 by7Var2 = new by7(context, iwbVar);
        by7Var2.setTextColor(i3);
        by7Var2.setTextOffset(-bm.M(10.0f));
        by7Var2.setItemCount(5);
        by7Var2.setMinValue(0);
        by7Var2.setMaxValue(239);
        by7Var2.setValue(120);
        by7Var2.setWrapSelectorWheel(false);
        by7Var2.setFormatter(new qh(calendar, i5, (byte) 0));
        by7 by7Var3 = new by7(context, iwbVar);
        by7Var3.setContentDescriptionCallback(new vb((byte) 1));
        by7Var3.setWrapSelectorWheel(true);
        by7Var3.setAllItemsCount(24);
        by7Var3.setItemCount(5);
        by7Var3.setTextColor(i3);
        by7Var3.setTextOffset(bm.M(10.0f));
        by7Var3.setMinValue(0);
        by7Var3.setMaxValue(23);
        by7Var3.setFormatter(new vg((byte) 15));
        by7 by7Var4 = new by7(context, iwbVar);
        by7Var4.setContentDescriptionCallback(new vb((byte) 2));
        by7Var4.setWrapSelectorWheel(true);
        by7Var4.setAllItemsCount(60);
        by7Var4.setItemCount(5);
        by7Var4.setTextColor(i3);
        by7Var4.setTextOffset(-bm.M(10.0f));
        by7Var4.setMinValue(0);
        by7Var4.setMaxValue(59);
        by7Var4.setValue(0);
        by7Var4.setFormatter(new vg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        by7Var4.setValue(calendar.get(12));
        by7Var3.setValue(calendar.get(11));
        by7Var.setValue(calendar.get(5));
        by7Var2.setValue(calendar.get(2) + 120);
        dtb dtbVar = new dtb(kh6.a0(null, null, 2131742274, "", "").trim(), 16.0f, null);
        dtbVar.o(bm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar.a();
        dtbVar.l(1);
        dtbVar.m(i3);
        dtb dtbVar2 = new dtb(":", 18.0f, null);
        dtbVar2.o(bm.M(100.0f));
        dtbVar2.a();
        dtbVar2.l(1);
        dtbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ej ejVar = new ej(context, by7Var2, by7Var, by7Var3, by7Var4);
        ejVar.setOrientation(1);
        frameLayout.addView(ejVar, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ejVar.addView(frameLayout2, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131746002, null));
        textView.setTextColor(i3);
        lu2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 11));
        h7 h7Var = new h7(context, dtbVar2, by7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ejVar.addView(h7Var, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(iwbVar, context, true);
        rh rhVar = new rh(l61Var, by7Var, by7Var2, by7Var3, by7Var4);
        h7Var.addView(by7Var, k1f.l(0.2f, 0, 270));
        h7Var.addView(by7Var2, k1f.l(0.4f, 0, 270));
        h7Var.addView(by7Var3, k1f.l(0.2f, 0, 270));
        h7Var.addView(by7Var4, k1f.l(0.2f, 0, 270));
        by7Var.setOnValueChangedListener(rhVar);
        by7Var2.setOnValueChangedListener(rhVar);
        by7Var3.setOnValueChangedListener(rhVar);
        by7Var4.setOnValueChangedListener(rhVar);
        boolean[] zArr = {true};
        l61Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        l61Var.f();
        ejVar.addView(l61Var, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        l61Var.setOnClickListener(new sh(zArr, by7Var, by7Var2, by7Var3, by7Var4, iu3Var, new int[1], oo6Var));
        vy0 vy0Var = (vy0) oo6Var.a;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        dk.c(l61Var, by7Var, by7Var2, by7Var3, by7Var4);
    }

    public final void E(k92 k92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(kh6.M0(2131751702, null), kh6.M0(2131743505, null), "http://", true, this.d2, new n01(this, i, selectionEnd, k92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        iwb iwbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new gvb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new gvb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new gvb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new gvb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new gvb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new gvb(obj6, 0));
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
            int e = y99.e(getText(), i2, selectionEnd2, false);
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
                iwbVar = S.getResourceProvider();
            } else {
                iwbVar = null;
            }
            ?? wz0Var = new wz0(context, null, false, false, 2, iwbVar);
            iwb iwbVar2 = iwbVar;
            wz0Var.X1 = 1;
            wz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            wz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            wz0Var.b2 = true;
            wz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            wz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = nwb.G6;
            lxb.s(imageView, i4, iwbVar2, PorterDuff.Mode.SRC_ATOP);
            pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.w0(i4, wz0Var.H0)), 1, -1);
            hxb K = lxb.K(0.1f, i4);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, K, iwbVar2);
            wz0Var.k1.addView(imageView, k1f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            w7f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new fcc(wz0Var, (byte) 2));
            String C0 = dcc.C0();
            wz0Var.W1 = C0;
            if (C0 == null) {
                wz0Var.W1 = ndc.j();
            }
            wz0Var.B1 = false;
            wz0Var.A1 = bm.M(12.0f);
            int i5 = nwb.a7;
            wz0Var.o0(nwb.w0(i5, wz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            wz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, nwb.w0(i5, wz0Var.H0)), nwb.w0(i5, wz0Var.H0), nwb.w0(i5, wz0Var.H0)}));
            l61 l61Var = new l61(iwbVar2, context, true);
            l61Var.setRoundRadius(24);
            wz0Var.Q1 = l61Var;
            l61Var.setText(kh6.M0(2131747497, null));
            FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = wz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(l61Var, d);
            wz0Var.b.addView(frameLayout, k1f.e(-1, -2, 80));
            int i8 = wz0Var.s0;
            int M = bm.M(66.0f);
            hf9 hf9Var = wz0Var.j1;
            hf9Var.setPadding(i8, 0, i8, M);
            hf9Var.setClipToPadding(false);
            hf9Var.y1();
            hf9Var.setOnItemClickListener(new l0(wz0Var, iwbVar2, (byte) 23));
            je3 je3Var = new je3();
            je3Var.m = false;
            je3Var.C = false;
            je3Var.o(t63.h);
            je3Var.n(350L);
            hf9Var.setItemAnimator(je3Var);
            wz0Var.a2.O(false);
            wz0Var.R1 = subSequence;
            z0f.b(subSequence.toString(), new j1c(wz0Var, (byte) 3), new bqb((byte) 24), false);
            wz0Var.U1 = new ew3(this, i3, selectionEnd);
            wz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, iw3 iw3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        iwb iwbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        de deVar = alertDialog$Builder2.a;
        deVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final gu0 gu0Var = new gu0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setText(str4);
        lxb.X(gu0Var, nwb.j5, iwbVar);
        gu0Var.setHintText(str2);
        lxb.l(gu0Var, 35, nwb.L6, iwbVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        lxb.F(gu0Var, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        lxb.C(gu0Var, nwb.lg, iwbVar);
        lxb.l(gu0Var, 36, nwb.mg, iwbVar);
        frameLayout.addView(gu0Var, k1f.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(kh6.M0(2131747101, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = nwb.o6;
        int w0 = nwb.w0(i2, iwbVar);
        lxb.X(textView, i2, iwbVar);
        int M = bm.M(6.0f);
        int r1 = nwb.r1(0.12f, w0);
        int r12 = nwb.r1(0.15f, w0);
        pg0 i0 = nwb.i0(M, M, M, M, r1, r12, r12);
        hxb K = lxb.K(0.12f, i2);
        hxb K2 = lxb.K(0.15f, i2);
        textView.setBackground(i0);
        lxb.j(textView, i0, K, K2, iwbVar);
        w7f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, k1f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        vg7 vg7Var = new vg7(this, z, gu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, vg7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(vg7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                mf4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        vg7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(kh6.M0(2131747497, null), new n92(iw3Var, gu0Var, (byte) 28));
        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
        if (z2) {
            this.c2 = deVar;
            deVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b) {
                        case 0:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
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
                            bm.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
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
            int M2 = bm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = bm.M(36.0f);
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
            dy6.f(new gvb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            hw3 hw3Var = this.U1;
            if (hw3Var != null) {
                hw3Var.o();
            }
        }
    }

    @Override
    public void b(int i, int i2, int i3) {
        gvb[] gvbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (gvb gvbVar : (gvb[]) text.getSpans(i2, min, gvb.class)) {
                fvb fvbVar = gvbVar.b;
                int i5 = fvbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(gvbVar);
                    int spanEnd = text.getSpanEnd(gvbVar);
                    text.removeSpan(gvbVar);
                    if (spanStart < i2) {
                        text.setSpan(new gvb(new fvb(fvbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new gvb(new fvb(fvbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        fvb fvbVar2 = new fvb(fvbVar);
                        fvbVar2.a = i6;
                        text.setSpan(new gvb(fvbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            hw3 hw3Var = this.U1;
            if (hw3Var != null) {
                hw3Var.o();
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
                gvb[] gvbVarArr = (gvb[]) text.getSpans(max, min, gvb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < gvbVarArr.length; i7++) {
                            gvb gvbVar = gvbVarArr[i7];
                            int i8 = gvbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(gvbVar);
                                int spanEnd = text.getSpanEnd(gvbVarArr[i7]);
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
            int w0 = nwb.w0(nwb.Jd, this.a2);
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
            mf4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(2131296510, kh6.M0(2131744852, null)));
            v4Var.b(new s4(2131296493, kh6.M0(2131753657, null)));
            v4Var.b(new s4(2131296499, kh6.M0(2131748825, null)));
            v4Var.b(new s4(2131296501, kh6.M0(2131748085, null)));
            v4Var.b(new s4(2131296511, kh6.M0(2131744023, null)));
            v4Var.b(new s4(2131296514, kh6.M0(2131743477, null)));
            v4Var.b(new s4(2131296500, kh6.M0(2131751702, null)));
            v4Var.b(new s4(2131296505, kh6.M0(2131746003, null)));
            v4Var.b(new s4(2131296495, kh6.M0(2131750543, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(51.0f));
            mf4.g(e, true);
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
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + bm.M(0.5f);
                } catch (Exception e3) {
                    mf4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    dy3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                    if (bnVarArr != null) {
                        for (bn bnVar : bnVarArr) {
                            bnVar.applyFontMetrics(getPaint().getFontMetricsInt(), qm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    x99[] x99VarArr = (x99[]) getText().getSpans(max, min, x99.class);
                    if (x99VarArr != null && x99VarArr.length > 0) {
                        x99[] x99VarArr2 = (x99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), x99.class);
                        for (int i2 = 0; i2 < x99VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(x99VarArr2[i2]);
                            spannableStringBuilder.removeSpan(x99VarArr2[i2].a);
                        }
                    } else {
                        y99.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max2, min2));
                    bm.X(getContext()).closeContextMenu();
                    ko4 ko4Var = this.Z0;
                    if (ko4Var != null) {
                        ko4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max3, min3));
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
            mf4.g(th, true);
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

    public void setDelegate(hw3 hw3Var) {
        this.U1 = hw3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new dtb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new dw3(new gw3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new dw3(new gw3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
