package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
public class lq extends ImageView {
    public final qy4 a;
    public final kq b;
    public boolean c;

    public lq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g3c.a(context);
        this.c = false;
        j1c.a(getContext(), this);
        qy4 qy4Var = new qy4(this);
        this.a = qy4Var;
        qy4Var.h(attributeSet, i);
        kq kqVar = new kq(this);
        this.b = kqVar;
        kqVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            qy4Var.b();
        }
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            return qy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            return qy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        c64 c64Var;
        kq kqVar = this.b;
        if (kqVar == null || (c64Var = (c64) kqVar.d) == null) {
            return null;
        }
        return (ColorStateList) c64Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        c64 c64Var;
        kq kqVar = this.b;
        if (kqVar == null || (c64Var = (c64) kqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) c64Var.d;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            qy4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            qy4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        kq kqVar = this.b;
        if (kqVar != null && drawable != null && !this.c) {
            kqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kqVar != null) {
            kqVar.c();
            if (!this.c) {
                ImageView imageView = (ImageView) kqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(kqVar.b);
                }
            }
        }
    }

    @Override
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override
    public void setImageResource(int i) {
        kq kqVar = this.b;
        if (kqVar != null) {
            ImageView imageView = (ImageView) kqVar.c;
            if (i != 0) {
                Drawable a = e2e.a(imageView.getContext(), i);
                if (a != null) {
                    bu3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            kqVar.c();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            qy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        qy4 qy4Var = this.a;
        if (qy4Var != null) {
            qy4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kq kqVar = this.b;
        if (kqVar != null) {
            c64 c64Var = (c64) kqVar.d;
            c64 c64Var2 = c64Var;
            if (c64Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                c64Var2 = obj;
            }
            c64Var2.c = colorStateList;
            c64Var2.b = true;
            kqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kq kqVar = this.b;
        if (kqVar != null) {
            c64 c64Var = (c64) kqVar.d;
            c64 c64Var2 = c64Var;
            if (c64Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                c64Var2 = obj;
            }
            c64Var2.d = mode;
            c64Var2.a = true;
            kqVar.c();
        }
    }
}
