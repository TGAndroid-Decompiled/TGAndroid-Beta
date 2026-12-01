package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class un2 extends LinearLayout {
    public final tn2 a;
    public final tn2 b;
    public final tn2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final vn2 f;

    public un2(vn2 vn2Var, Context context) {
        super(context);
        this.f = vn2Var;
        setOrientation(1);
        setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        tn2 tn2Var = new tn2(vn2Var, context);
        this.a = tn2Var;
        tn2Var.a(0);
        addView(tn2Var, uxe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        tn2 tn2Var2 = new tn2(vn2Var, context);
        this.b = tn2Var2;
        tn2Var2.a(1);
        addView(tn2Var2, uxe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        tn2 tn2Var3 = new tn2(vn2Var, context);
        this.c = tn2Var3;
        tn2Var3.a(2);
        addView(tn2Var3, uxe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, uxe.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0(2131747384, null).toUpperCase());
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, uxe.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(ctb.b0(gl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ve6.M0(2131751311, null), 6);
        editTextBoldCursor.setTypeface(gl.o());
        editTextBoldCursor.addTextChangedListener(new l48(this));
        editTextBoldCursor.setOnFocusChangeListener(new ft0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new lh((byte) 3));
        linearLayout.addView(editTextBoldCursor, uxe.o(72, 36));
    }
}
