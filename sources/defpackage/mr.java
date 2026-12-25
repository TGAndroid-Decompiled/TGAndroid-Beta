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
    public final w35 a;
    public final lr b;
    public boolean c;

    public mr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ncc.a(context);
        this.c = false;
        lac.a(getContext(), this);
        w35 w35Var = new w35(this);
        this.a = w35Var;
        w35Var.h(attributeSet, i);
        lr lrVar = new lr(this);
        this.b = lrVar;
        lrVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.b();
        }
        lr lrVar = this.b;
        if (lrVar != null) {
            lrVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        ba4 ba4Var;
        lr lrVar = this.b;
        if (lrVar == null || (ba4Var = (ba4) lrVar.d) == null) {
            return null;
        }
        return (ColorStateList) ba4Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        ba4 ba4Var;
        lr lrVar = this.b;
        if (lrVar == null || (ba4Var = (ba4) lrVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) ba4Var.e;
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
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.j(i);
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
                Drawable a = fee.a(imageView.getContext(), i);
                if (a != null) {
                    xx3.a(a);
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
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        lr lrVar = this.b;
        if (lrVar != null) {
            ba4 ba4Var = (ba4) lrVar.d;
            if (ba4Var == null) {
                ba4Var = new ba4();
                lrVar.d = ba4Var;
            }
            ba4Var.d = colorStateList;
            ba4Var.c = true;
            lrVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        lr lrVar = this.b;
        if (lrVar != null) {
            ba4 ba4Var = (ba4) lrVar.d;
            if (ba4Var == null) {
                ba4Var = new ba4();
                lrVar.d = ba4Var;
            }
            ba4Var.e = mode;
            ba4Var.b = true;
            lrVar.d();
        }
    }
}
