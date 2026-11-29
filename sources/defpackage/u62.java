package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u62 extends ga9 implements sk5 {
    public Drawable a;
    private final Path b = new Path();
    public final Drawable c;
    public final j62 d;
    public final ChatAttachAlertPhotoLayout e;

    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, j62 j62Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.d = j62Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230928).mutate();
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        h(null, this.d, rhbVar, rectF);
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        h(canvas, recyclerView, null, null);
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        h(canvas, this.d, null, rectF);
    }

    public final void h(Canvas canvas, RecyclerView recyclerView, rhb rhbVar, RectF rectF) {
        int top;
        t62 t62Var;
        boolean z;
        boolean z2;
        boolean z3;
        t62 t62Var2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        if (!chatAttachAlertPhotoLayout.e0 && !chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.H.e && !chatAttachAlertPhotoLayout.P0 && !chatAttachAlertPhotoLayout.Q0) {
            xa9 L = recyclerView.L(0);
            if (L != null) {
                top = L.a.getTop();
            } else {
                L = recyclerView.L(chatAttachAlertPhotoLayout.N0);
                if (L != null) {
                    top = (L.a.getTop() - hm.L(2.0f)) - chatAttachAlertPhotoLayout.L0;
                } else if (rhbVar != null) {
                    rhbVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int left = L.a.getLeft();
            int i = chatAttachAlertPhotoLayout.L0;
            int i2 = left + i;
            int L2 = hm.L(2.0f) + (i << 1) + top;
            if (rhbVar != null) {
                rhbVar.a(left);
                rhbVar.a(top);
                rhbVar.a(i2);
                rhbVar.a(L2);
            }
            if (rectF == null || rectF.intersects(left, top, i2, L2)) {
                Drawable drawable = this.c;
                if (rhbVar != null) {
                    if (this.a != null && ((t62Var2 = chatAttachAlertPhotoLayout.Q) == null || !t62Var2.isInited() || chatAttachAlertPhotoLayout.O)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rhbVar.b(z);
                    if (chatAttachAlertPhotoLayout.Q != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rhbVar.b(z2);
                    if (drawable != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rhbVar.b(z3);
                }
                if (canvas != null) {
                    float L3 = hm.L(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = top;
                    this.b.addRoundRect(f, f2, i2 + L3, L2 + L3, L3, L3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.b);
                    if (this.a != null && ((t62Var = chatAttachAlertPhotoLayout.Q) == null || !t62Var.isInited() || chatAttachAlertPhotoLayout.O)) {
                        this.a.setBounds(left, top, i2, L2);
                        this.a.draw(canvas);
                    }
                    t62 t62Var3 = chatAttachAlertPhotoLayout.Q;
                    if (t62Var3 != null) {
                        t62Var3.b = true;
                        canvas.save();
                        canvas.clipRect(left, top, i2, L2);
                        canvas.translate(f, f2);
                        chatAttachAlertPhotoLayout.Q.draw(canvas);
                        canvas.restore();
                        chatAttachAlertPhotoLayout.Q.b = false;
                    }
                    if (drawable != null) {
                        int L4 = hm.L(24.0f);
                        int x = ow6.x(7.0f, i2, L4);
                        int L5 = hm.L(7.0f) + top;
                        drawable.setBounds(x, L5, x + L4, L4 + L5);
                        drawable.draw(canvas);
                    }
                    canvas.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.F.invalidate();
                    }
                }
            }
        } else if (rhbVar != null) {
            rhbVar.b = true;
        }
    }

    public final void i() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        if (bitmap != null) {
            this.a = new BitmapDrawable(chatAttachAlertPhotoLayout.getContext().getResources(), bitmap);
        } else {
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231496).mutate();
        }
        j62 j62Var = chatAttachAlertPhotoLayout.F;
        if (j62Var != null) {
            j62Var.invalidate();
        }
    }
}
