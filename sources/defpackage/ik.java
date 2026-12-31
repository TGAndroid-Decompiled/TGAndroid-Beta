package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ik extends rf9 {
    public final ii m1;

    public ik(Context context, int i, j63 j63Var, ii iiVar) {
        super(1, j63Var, context, true);
        int i2;
        this.m1 = iiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, g2i.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624198, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, g2i.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 24.0f);
        bwe.X(textView, ave.d5, j63Var);
        if (i == 0) {
            textView.setText(rf6.M0(2131745720, null));
        } else if (i == 6) {
            textView.setText(rf6.M0(2131745722, null));
        } else if (i == 1) {
            textView.setText(rf6.M0(2131745719, null));
        } else if (i == 2) {
            textView.setText(rf6.M0(2131745723, null));
        } else if (i == 5) {
            textView.setText(rf6.M0(2131745721, null));
        } else if (i == 100) {
            textView.setText(rf6.M0(2131745759, null));
        }
        TextView m = qp8.m(frameLayout, textView, g2i.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        bwe.X(m, ave.l5, j63Var);
        dd8.o(m, 1, null, 2131745746);
        frameLayout.addView(m, g2i.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        bwe.D(editTextBoldCursor, ave.B6, j63Var);
        int i3 = ave.A6;
        bwe.X(editTextBoldCursor, i3, j63Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        bwe.F(editTextBoldCursor, ave.e6, ave.f6, ave.j7, j63Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(rf6.M0(2131745747, null));
        bwe.l(editTextBoldCursor, 30, i3, j63Var);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(sue.f(ave.xi, 8.0f));
        frameLayout2.addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        bwe.X(textView2, ave.Bi, j63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        frameLayout2.addView(textView2, g2i.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(rf6.M0(2131745737, null));
        u8i.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, g2i.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
