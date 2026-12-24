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
public class mr extends ImageView {
    public final y35 a;
    public final lr b;
    public boolean c;

    public mr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        xdc.a(context);
        this.c = false;
        ubc.a(getContext(), this);
        y35 y35Var = new y35(this);
        this.a = y35Var;
        y35Var.h(attributeSet, i);
        lr lrVar = new lr(this);
        this.b = lrVar;
        lrVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.b();
        }
        lr lrVar = this.b;
        if (lrVar != null) {
            lrVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        da4 da4Var;
        lr lrVar = this.b;
        if (lrVar == null || (da4Var = (da4) lrVar.d) == null) {
            return null;
        }
        return (ColorStateList) da4Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        da4 da4Var;
        lr lrVar = this.b;
        if (lrVar == null || (da4Var = (da4) lrVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) da4Var.e;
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
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        lr lrVar = this.b;
        if (lrVar != null) {
            lrVar.d();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        lr lrVar = this.b;
        if (lrVar != null && drawable != null && !this.c) {
            lrVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (lrVar != null) {
            lrVar.d();
            if (!this.c) {
                ImageView imageView = (ImageView) lrVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(lrVar.b);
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
        lr lrVar = this.b;
        if (lrVar != null) {
            ImageView imageView = (ImageView) lrVar.c;
            if (i != 0) {
                Drawable a = kfe.a(imageView.getContext(), i);
                if (a != null) {
                    zx3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            lrVar.d();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        lr lrVar = this.b;
        if (lrVar != null) {
            lrVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        lr lrVar = this.b;
        if (lrVar != null) {
            da4 da4Var = (da4) lrVar.d;
            if (da4Var == null) {
                da4Var = new da4();
                lrVar.d = da4Var;
            }
            da4Var.d = colorStateList;
            da4Var.c = true;
            lrVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        lr lrVar = this.b;
        if (lrVar != null) {
            da4 da4Var = (da4) lrVar.d;
            if (da4Var == null) {
                da4Var = new da4();
                lrVar.d = da4Var;
            }
            da4Var.e = mode;
            da4Var.b = true;
            lrVar.d();
        }
    }
}
