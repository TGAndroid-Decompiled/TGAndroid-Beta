package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sj extends cr9 {
    public final ih m1;

    public sj(Context context, int i, y93 y93Var, ih ihVar) {
        super(1, y93Var, context, true);
        int i2;
        this.m1 = ihVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, zdf.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624197, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, zdf.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 24.0f);
        m7c.X(textView, j6c.d5, y93Var);
        if (i == 0) {
            textView.setText(on6.M0(2131745795, null));
        } else if (i == 6) {
            textView.setText(on6.M0(2131745797, null));
        } else if (i == 1) {
            textView.setText(on6.M0(2131745794, null));
        } else if (i == 2) {
            textView.setText(on6.M0(2131745798, null));
        } else if (i == 5) {
            textView.setText(on6.M0(2131745796, null));
        } else if (i == 100) {
            textView.setText(on6.M0(2131745834, null));
        }
        TextView l = wz8.l(frameLayout, textView, zdf.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        m7c.X(l, j6c.l5, y93Var);
        le9.q(l, 1, null, 2131745821);
        frameLayout.addView(l, zdf.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        m7c.D(editTextBoldCursor, j6c.B6, y93Var);
        int i3 = j6c.A6;
        m7c.X(editTextBoldCursor, i3, y93Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        m7c.F(editTextBoldCursor, j6c.e6, j6c.f6, j6c.j7, y93Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(on6.M0(2131745822, null));
        m7c.l(editTextBoldCursor, 30, i3, y93Var);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(b6c.f(j6c.xi, 8.0f));
        frameLayout2.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        m7c.X(textView2, j6c.Bi, y93Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        frameLayout2.addView(textView2, zdf.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(on6.M0(2131745812, null));
        nkf.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, zdf.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
