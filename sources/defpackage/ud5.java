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
public final class ud5 extends ug5 {
    public final zd5 n1;

    public ud5(zd5 zd5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = zd5Var;
        int i4 = nwb.Ug;
        int x0 = nwb.x0(null, i4, false);
        lxb.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        qg5 qg5Var = new qg5(this, context);
        this.b = qg5Var;
        qg5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (we2.W(chat)) {
            textView.setText(kh6.M0(2131743051, null));
        } else {
            textView.setText(kh6.M0(2131742833, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, k1f.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(kh6.M0(2131742832, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, k1f.d(-2, -2.0f, (kh6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        wqc wqcVar = new wqc(context);
        this.h1 = wqcVar;
        wqcVar.setClipChildren(false);
        wqcVar.setOffscreenPageLimit(4);
        wqcVar.setClipToPadding(false);
        bm.z3(wqcVar, 2130706432);
        wqcVar.setAdapter(new tg5(this, (byte) 0));
        wqcVar.setPageMargin(0);
        this.b.addView(wqcVar, k1f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        wqcVar.b(new rg5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{x0, 0}));
        this.b.addView(view, k1f.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, x0}));
        this.b.addView(view2, k1f.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        sg5 sg5Var = new sg5(this, getContext());
        this.i1 = sg5Var;
        sg5Var.setMinWidth(bm.M(64.0f));
        sg5Var.setTag(-1);
        sg5Var.setTextSize(1, 14.0f);
        int i6 = nwb.ch;
        lxb.X(sg5Var, i6, null);
        sg5Var.setGravity(17);
        sg5Var.setTypeface(bm.o());
        sg5Var.setText(kh6.M0(2131742834, null));
        int M = bm.M(6.0f);
        int o = vo2.o(nwb.x0(null, i6, false), 76);
        sg5Var.setForeground(nwb.i0(M, M, M, M, 0, o, o));
        sg5Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        sg5Var.setOnClickListener(new tf5(this, (byte) 3));
        this.b.addView(sg5Var, k1f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, k1f.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(bm.o());
            this.k1[i7].setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], k1f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(kh6.M0(2131742837, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(kh6.M0(2131742835, null));
            } else {
                textViewArr2[i7].setText(kh6.M0(2131742836, null));
            }
            this.k1[i7].setOnClickListener(new w0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = nwb.eh;
        de deVar = alertDialog$Builder.a;
        deVar.J = i3;
        xe5 xe5Var = this.n1.b;
        xe5Var.m2 = false;
        deVar.S = kh6.M0(2131742911, null);
        if (i == 0) {
            if (xe5Var.P2.b.rtmp_stream) {
                i2 = 2131742914;
            } else {
                i2 = 2131742912;
            }
            deVar.U = kh6.M0(i2, null);
        } else {
            int i4 = 2131742913;
            if (we2.W(xe5Var.O2)) {
                if (!xe5Var.P2.b.rtmp_stream) {
                    i4 = 2131743042;
                }
                deVar.U = kh6.M0(i4, null);
            } else {
                if (!xe5Var.P2.b.rtmp_stream) {
                    i4 = 2131742910;
                }
                deVar.U = kh6.M0(i4, null);
            }
        }
        deVar.y0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(nwb.U(getContext(), nwb.x0(null, nwb.ci, false), nwb.x0(null, nwb.di, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = nwb.ch;
        lxb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(kh6.M0(2131742928, null));
        editTextBoldCursor.setImeOptions(6);
        lxb.D(editTextBoldCursor, nwb.dh, null);
        lxb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, k1f.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new ph4(alertDialog$Builder, (byte) 2));
        deVar.k(nwb.x0(null, nwb.Ug, false));
        deVar.setOnShowListener(new td5(this, deVar, editTextBoldCursor, (byte) 1));
        deVar.setOnDismissListener(new rh4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(kh6.M0(2131744505, null), new wf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new oh4(editTextBoldCursor, (byte) 2));
        deVar.k(nwb.x0(null, nwb.jh, false));
        deVar.show();
        deVar.p(nwb.x0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
