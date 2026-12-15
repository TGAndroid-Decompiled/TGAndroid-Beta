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
    public final ty4 a;
    public final kq b;
    public boolean c;

    public lq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k3c.a(context);
        this.c = false;
        n1c.a(getContext(), this);
        ty4 ty4Var = new ty4(this);
        this.a = ty4Var;
        ty4Var.h(attributeSet, i);
        kq kqVar = new kq(this);
        this.b = kqVar;
        kqVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.b();
        }
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            return ty4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            return ty4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        d64 d64Var;
        kq kqVar = this.b;
        if (kqVar == null || (d64Var = (d64) kqVar.d) == null) {
            return null;
        }
        return (ColorStateList) d64Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        d64 d64Var;
        kq kqVar = this.b;
        if (kqVar == null || (d64Var = (d64) kqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) d64Var.d;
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
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.j(i);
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
                Drawable a = i2e.a(imageView.getContext(), i);
                if (a != null) {
                    cu3.a(a);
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
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kq kqVar = this.b;
        if (kqVar != null) {
            d64 d64Var = (d64) kqVar.d;
            d64 d64Var2 = d64Var;
            if (d64Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                d64Var2 = obj;
            }
            d64Var2.c = colorStateList;
            d64Var2.b = true;
            kqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kq kqVar = this.b;
        if (kqVar != null) {
            d64 d64Var = (d64) kqVar.d;
            d64 d64Var2 = d64Var;
            if (d64Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                d64Var2 = obj;
            }
            d64Var2.d = mode;
            d64Var2.a = true;
            kqVar.c();
        }
    }
}
