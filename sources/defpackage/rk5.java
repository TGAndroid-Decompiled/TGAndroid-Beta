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
public final class rk5 extends qn5 {
    public final wk5 q1;

    public rk5(wk5 wk5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.q1 = wk5Var;
        int i4 = d7c.Og;
        int v0 = d7c.v0(null, i4, false);
        f8c.x(this.b, this.t0, i4, null, PorterDuff.Mode.MULTIPLY);
        mn5 mn5Var = new mn5(this, context);
        this.b = mn5Var;
        mn5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (fh2.W(chat)) {
            textView.setText(uo6.M0(2131742911, null));
        } else {
            textView.setText(uo6.M0(2131742693, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, eff.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(uo6.M0(2131742692, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        y3d y3dVar = new y3d(context);
        this.k1 = y3dVar;
        y3dVar.setClipChildren(false);
        y3dVar.setOffscreenPageLimit(4);
        y3dVar.setClipToPadding(false);
        cn.A3(y3dVar, 2130706432);
        y3dVar.setAdapter(new pn5(this, (byte) 0));
        y3dVar.setPageMargin(0);
        this.b.addView(y3dVar, eff.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        y3dVar.b(new nn5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, eff.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, eff.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        on5 on5Var = new on5(this, getContext());
        this.l1 = on5Var;
        on5Var.setMinWidth(cn.M(64.0f));
        on5Var.setTag(-1);
        on5Var.setTextSize(1, 14.0f);
        int i6 = d7c.Wg;
        f8c.X(on5Var, i6, null);
        on5Var.setGravity(17);
        on5Var.setTypeface(cn.o());
        on5Var.setText(uo6.M0(2131742694, null));
        int M = cn.M(6.0f);
        int p = mr2.p(d7c.v0(null, i6, false), 76);
        on5Var.setForeground(d7c.h0(M, M, M, M, 0, p, p));
        on5Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
        on5Var.setOnClickListener(new w75(this, (byte) 6));
        this.b.addView(on5Var, eff.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, eff.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.n1[i7].setTextSize(1, 12.0f);
            this.n1[i7].setTextColor(-1);
            this.n1[i7].setTypeface(cn.o());
            this.n1[i7].setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            this.n1[i7].setGravity(16);
            this.n1[i7].setSingleLine(true);
            this.m1.addView(this.n1[i7], eff.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i7 == 0) {
                textViewArr2[i7].setText(uo6.M0(2131742697, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(uo6.M0(2131742695, null));
            } else {
                textViewArr2[i7].setText(uo6.M0(2131742696, null));
            }
            this.n1[i7].setOnClickListener(new v0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void A0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = d7c.Yg;
        ef efVar = alertDialog$Builder.a;
        efVar.M = i3;
        ul5 ul5Var = this.q1.b;
        ul5Var.p2 = false;
        efVar.V = uo6.M0(2131742771, null);
        if (i == 0) {
            if (ul5Var.S2.b.rtmp_stream) {
                i2 = 2131742774;
            } else {
                i2 = 2131742772;
            }
            efVar.X = uo6.M0(i2, null);
        } else {
            int i4 = 2131742773;
            if (fh2.W(ul5Var.R2)) {
                if (!ul5Var.S2.b.rtmp_stream) {
                    i4 = 2131742902;
                }
                efVar.X = uo6.M0(i4, null);
            } else {
                if (!ul5Var.S2.b.rtmp_stream) {
                    i4 = 2131742770;
                }
                efVar.X = uo6.M0(i4, null);
            }
        }
        efVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(d7c.S(getContext(), d7c.v0(null, d7c.Wh, false), d7c.v0(null, d7c.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = d7c.Wg;
        f8c.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(uo6.M0(2131742788, null));
        editTextBoldCursor.setImeOptions(6);
        f8c.D(editTextBoldCursor, d7c.Xg, null);
        f8c.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, eff.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new vm4(alertDialog$Builder, (byte) 2));
        efVar.k(d7c.v0(null, d7c.Og, false));
        efVar.setOnShowListener(new pk5(this, efVar, editTextBoldCursor, (byte) 1));
        efVar.setOnDismissListener(new xm4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(uo6.M0(2131744368, null), new xg(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new um4(editTextBoldCursor, (byte) 2));
        efVar.k(d7c.v0(null, d7c.dh, false));
        efVar.show();
        efVar.p(d7c.v0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
