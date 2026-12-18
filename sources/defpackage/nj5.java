package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nj5 extends nm5 {
    public final sj5 q1;

    public nj5(sj5 sj5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.q1 = sj5Var;
        int i4 = j6c.Og;
        int v0 = j6c.v0(null, i4, false);
        m7c.x(this.b, this.t0, i4, null, PorterDuff.Mode.MULTIPLY);
        jm5 jm5Var = new jm5(this, context);
        this.b = jm5Var;
        jm5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (dg2.W(chat)) {
            textView.setText(on6.M0(2131742984, null));
        } else {
            textView.setText(on6.M0(2131742766, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, zdf.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(on6.M0(2131742765, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        z2d z2dVar = new z2d(context);
        this.k1 = z2dVar;
        z2dVar.setClipChildren(false);
        z2dVar.setOffscreenPageLimit(4);
        z2dVar.setClipToPadding(false);
        cm.z3(z2dVar, 2130706432);
        z2dVar.setAdapter(new mm5(this, (byte) 0));
        z2dVar.setPageMargin(0);
        this.b.addView(z2dVar, zdf.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        z2dVar.b(new km5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, zdf.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, zdf.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        lm5 lm5Var = new lm5(this, getContext());
        this.l1 = lm5Var;
        lm5Var.setMinWidth(cm.M(64.0f));
        lm5Var.setTag(-1);
        lm5Var.setTextSize(1, 14.0f);
        int i6 = j6c.Wg;
        m7c.X(lm5Var, i6, null);
        lm5Var.setGravity(17);
        lm5Var.setTypeface(cm.o());
        lm5Var.setText(on6.M0(2131742767, null));
        int M = cm.M(6.0f);
        int o = lq2.o(j6c.v0(null, i6, false), 76);
        lm5Var.setForeground(j6c.g0(M, M, M, M, 0, o, o));
        lm5Var.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
        lm5Var.setOnClickListener(new ck5(this, (byte) 4));
        this.b.addView(lm5Var, zdf.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, zdf.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.n1[i7].setTextSize(1, 12.0f);
            this.n1[i7].setTextColor(-1);
            this.n1[i7].setTypeface(cm.o());
            this.n1[i7].setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            this.n1[i7].setGravity(16);
            this.n1[i7].setSingleLine(true);
            this.m1.addView(this.n1[i7], zdf.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i7 == 0) {
                textViewArr2[i7].setText(on6.M0(2131742770, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(on6.M0(2131742768, null));
            } else {
                textViewArr2[i7].setText(on6.M0(2131742769, null));
            }
            this.n1[i7].setOnClickListener(new v0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void y0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = j6c.Yg;
        ee eeVar = alertDialog$Builder.a;
        eeVar.M = i3;
        rk5 rk5Var = this.q1.b;
        rk5Var.p2 = false;
        eeVar.V = on6.M0(2131742844, null);
        if (i == 0) {
            if (rk5Var.S2.b.rtmp_stream) {
                i2 = 2131742847;
            } else {
                i2 = 2131742845;
            }
            eeVar.X = on6.M0(i2, null);
        } else {
            int i4 = 2131742846;
            if (dg2.W(rk5Var.R2)) {
                if (!rk5Var.S2.b.rtmp_stream) {
                    i4 = 2131742975;
                }
                eeVar.X = on6.M0(i4, null);
            } else {
                if (!rk5Var.S2.b.rtmp_stream) {
                    i4 = 2131742843;
                }
                eeVar.X = on6.M0(i4, null);
            }
        }
        eeVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(j6c.R(getContext(), j6c.v0(null, j6c.Wh, false), j6c.v0(null, j6c.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = j6c.Wg;
        m7c.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(on6.M0(2131742861, null));
        editTextBoldCursor.setImeOptions(6);
        m7c.D(editTextBoldCursor, j6c.Xg, null);
        m7c.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, zdf.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new tl4(alertDialog$Builder, (byte) 2));
        eeVar.k(j6c.v0(null, j6c.Og, false));
        eeVar.setOnShowListener(new mj5(this, eeVar, editTextBoldCursor, (byte) 1));
        eeVar.setOnDismissListener(new vl4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(on6.M0(2131744439, null), new xf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(on6.M0(2131752564, null), new sl4(editTextBoldCursor, (byte) 2));
        eeVar.k(j6c.v0(null, j6c.dh, false));
        eeVar.show();
        eeVar.p(j6c.v0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
