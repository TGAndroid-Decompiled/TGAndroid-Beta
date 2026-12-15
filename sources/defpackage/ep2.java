package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ep2 extends LinearLayout {
    public final cp2 a;
    public final cp2 b;
    public final cp2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final fp2 f;

    public ep2(fp2 fp2Var, Context context) {
        super(context);
        this.f = fp2Var;
        setOrientation(1);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        cp2 cp2Var = new cp2(fp2Var, context);
        this.a = cp2Var;
        cp2Var.a(0);
        addView(cp2Var, h3f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        cp2 cp2Var2 = new cp2(fp2Var, context);
        this.b = cp2Var2;
        cp2Var2.a(1);
        addView(cp2Var2, h3f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        cp2 cp2Var3 = new cp2(fp2Var, context);
        this.c = cp2Var3;
        cp2Var3.a(2);
        addView(cp2Var3, h3f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, h3f.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(hi6.M0(2131747307, null).toUpperCase());
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, h3f.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(cyb.Y(bm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(hi6.M0(2131751313, null), 6);
        editTextBoldCursor.setTypeface(bm.o());
        editTextBoldCursor.addTextChangedListener(new dp2(this));
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 3));
        linearLayout.addView(editTextBoldCursor, h3f.o(72, 36));
    }
}
