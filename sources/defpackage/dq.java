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
public class dq extends ImageView {
    public final yx4 a;
    public final cq b;
    public boolean c;

    public dq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        r0c.a(context);
        this.c = false;
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, i);
        cq cqVar = new cq(this);
        this.b = cqVar;
        cqVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k54 k54Var;
        cq cqVar = this.b;
        if (cqVar == null || (k54Var = (k54) cqVar.d) == null) {
            return null;
        }
        return (ColorStateList) k54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k54 k54Var;
        cq cqVar = this.b;
        if (cqVar == null || (k54Var = (k54) cqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) k54Var.d;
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
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        cq cqVar = this.b;
        if (cqVar != null && drawable != null && !this.c) {
            cqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (cqVar != null) {
            cqVar.d();
            if (!this.c) {
                ImageView imageView = (ImageView) cqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(cqVar.b);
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
        cq cqVar = this.b;
        if (cqVar != null) {
            ImageView imageView = (ImageView) cqVar.c;
            if (i != 0) {
                Drawable a = pzd.a(imageView.getContext(), i);
                if (a != null) {
                    jt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            cqVar.d();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        cq cqVar = this.b;
        if (cqVar != null) {
            k54 k54Var = (k54) cqVar.d;
            k54 k54Var2 = k54Var;
            if (k54Var == null) {
                Object obj = new Object();
                cqVar.d = obj;
                k54Var2 = obj;
            }
            k54Var2.c = colorStateList;
            k54Var2.b = true;
            cqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        cq cqVar = this.b;
        if (cqVar != null) {
            k54 k54Var = (k54) cqVar.d;
            k54 k54Var2 = k54Var;
            if (k54Var == null) {
                Object obj = new Object();
                cqVar.d = obj;
                k54Var2 = obj;
            }
            k54Var2.d = mode;
            k54Var2.a = true;
            cqVar.d();
        }
    }
}
