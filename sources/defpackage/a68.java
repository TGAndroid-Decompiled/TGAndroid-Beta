package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a68 extends FrameLayout {
    public final byte a;
    public StaticLayout b;
    public float c;
    public final EditTextBoldCursor d;

    public a68(Context context, EditTextBoldCursor editTextBoldCursor, byte b) {
        super(context);
        this.a = b;
        this.d = editTextBoldCursor;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.d;
        switch (b) {
            case 0:
                if (this.b != null) {
                    canvas.save();
                    canvas.translate(pm.M(21.0f) + this.c, editTextBoldCursor.getLineY() + pm.M(3.0f));
                    this.b.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 1:
                if (this.b != null) {
                    canvas.save();
                    canvas.translate(pm.M(21.0f) + this.c, editTextBoldCursor.getLineY() + pm.M(3.0f));
                    this.b.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                if (this.b != null) {
                    canvas.save();
                    canvas.translate(pm.M(21.0f) + this.c, editTextBoldCursor.getLineY() + pm.M(3.0f));
                    this.b.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.d;
        int i3 = 0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i) - pm.M(34.0f);
                StaticLayout p = editTextBoldCursor.p(size);
                this.b = p;
                if (p != null) {
                    int lineCount = p.getLineCount();
                    if (lineCount > 1) {
                        i2 = View.MeasureSpec.makeMeasureSpec((this.b.getLineBottom(lineCount - 1) - this.b.getLineBottom(0)) + pm.M(64.0f), 1073741824);
                    }
                    if (rf6.a0) {
                        float f = 0.0f;
                        while (true) {
                            if (i3 < lineCount) {
                                if (this.b.getLineLeft(i3) != 0.0f) {
                                    this.c = 0.0f;
                                } else {
                                    f = Math.max(f, this.b.getLineWidth(i3));
                                    if (i3 == lineCount - 1) {
                                        this.c = size - f;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            case 1:
                int size2 = View.MeasureSpec.getSize(i) - pm.M(34.0f);
                StaticLayout p2 = editTextBoldCursor.p(size2);
                this.b = p2;
                if (p2 != null) {
                    int lineCount2 = p2.getLineCount();
                    if (lineCount2 > 1) {
                        i2 = View.MeasureSpec.makeMeasureSpec((this.b.getLineBottom(lineCount2 - 1) - this.b.getLineBottom(0)) + pm.M(64.0f), 1073741824);
                    }
                    if (rf6.a0) {
                        float f2 = 0.0f;
                        while (true) {
                            if (i3 < lineCount2) {
                                if (this.b.getLineLeft(i3) != 0.0f) {
                                    this.c = 0.0f;
                                } else {
                                    f2 = Math.max(f2, this.b.getLineWidth(i3));
                                    if (i3 == lineCount2 - 1) {
                                        this.c = size2 - f2;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                int size3 = View.MeasureSpec.getSize(i) - pm.M(34.0f);
                StaticLayout p3 = editTextBoldCursor.p(size3);
                this.b = p3;
                if (p3 != null) {
                    int lineCount3 = p3.getLineCount();
                    if (lineCount3 > 1) {
                        i2 = View.MeasureSpec.makeMeasureSpec((this.b.getLineBottom(lineCount3 - 1) - this.b.getLineBottom(0)) + pm.M(64.0f), 1073741824);
                    }
                    if (rf6.a0) {
                        float f3 = 0.0f;
                        while (true) {
                            if (i3 < lineCount3) {
                                if (this.b.getLineLeft(i3) != 0.0f) {
                                    this.c = 0.0f;
                                } else {
                                    f3 = Math.max(f3, this.b.getLineWidth(i3));
                                    if (i3 == lineCount3 - 1) {
                                        this.c = size3 - f3;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
        }
    }
}
