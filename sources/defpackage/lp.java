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
public class lp extends ImageView {
    public final ko a;
    public final kp b;
    public boolean c;

    public lp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        pvb.a(context);
        this.c = false;
        rtb.a(getContext(), this);
        ko koVar = new ko(this);
        this.a = koVar;
        koVar.g(attributeSet, i);
        kp kpVar = new kp(this);
        this.b = kpVar;
        kpVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ko koVar = this.a;
        if (koVar != null) {
            koVar.b();
        }
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ko koVar = this.a;
        if (koVar != null) {
            return koVar.e();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ko koVar = this.a;
        if (koVar != null) {
            return koVar.f();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        l34 l34Var;
        kp kpVar = this.b;
        if (kpVar == null || (l34Var = (l34) kpVar.d) == null) {
            return null;
        }
        return (ColorStateList) l34Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        l34 l34Var;
        kp kpVar = this.b;
        if (kpVar == null || (l34Var = (l34) kpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) l34Var.d;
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
        ko koVar = this.a;
        if (koVar != null) {
            koVar.h();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ko koVar = this.a;
        if (koVar != null) {
            koVar.i(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        kp kpVar = this.b;
        if (kpVar != null && drawable != null && !this.c) {
            kpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kpVar != null) {
            kpVar.b();
            if (!this.c) {
                ImageView imageView = (ImageView) kpVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(kpVar.b);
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
        kp kpVar = this.b;
        if (kpVar != null) {
            ImageView imageView = (ImageView) kpVar.c;
            if (i != 0) {
                Drawable a = vtd.a(imageView.getContext(), i);
                if (a != null) {
                    mr3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            kpVar.b();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ko koVar = this.a;
        if (koVar != null) {
            koVar.m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ko koVar = this.a;
        if (koVar != null) {
            koVar.n(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kp kpVar = this.b;
        if (kpVar != null) {
            l34 l34Var = (l34) kpVar.d;
            l34 l34Var2 = l34Var;
            if (l34Var == null) {
                Object obj = new Object();
                kpVar.d = obj;
                l34Var2 = obj;
            }
            l34Var2.c = colorStateList;
            l34Var2.b = true;
            kpVar.b();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kp kpVar = this.b;
        if (kpVar != null) {
            l34 l34Var = (l34) kpVar.d;
            l34 l34Var2 = l34Var;
            if (l34Var == null) {
                Object obj = new Object();
                kpVar.d = obj;
                l34Var2 = obj;
            }
            l34Var2.d = mode;
            l34Var2.a = true;
            kpVar.b();
        }
    }
}
