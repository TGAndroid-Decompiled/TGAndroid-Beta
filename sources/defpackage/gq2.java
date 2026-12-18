package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gq2 extends FrameLayout {
    public final TextView a;
    public final dq2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final jq2 f;

    public gq2(jq2 jq2Var, Context context) {
        super(context);
        this.f = jq2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        addView(textView, zdf.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        dq2 dq2Var = new dq2(jq2Var, context);
        this.b = dq2Var;
        addView(dq2Var, zdf.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(j6c.Y(cm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(on6.M0(2131751313, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(cm.o());
        editTextBoldCursor.addTextChangedListener(new h00(this));
        editTextBoldCursor.setOnFocusChangeListener(new qu0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new hi((byte) 2));
        addView(editTextBoldCursor, zdf.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(on6.M0(2131747273, null).toUpperCase());
                }
            } else {
                textView.setText(on6.M0(2131747272, null).toUpperCase());
            }
        } else {
            textView.setText(on6.M0(2131747270, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        dq2 dq2Var = this.b;
        dq2Var.d = lq2.o(dq2Var.e.o1, 255);
        dq2Var.a();
        dq2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        jq2 jq2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(jq2Var.o1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(jq2Var.o1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(jq2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(52.0f), 1073741824));
    }
}
