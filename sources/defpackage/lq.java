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
    public final sv4 a;
    public final kq b;
    public boolean c;

    public lq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        zvb.a(context);
        this.c = false;
        eub.a(getContext(), this);
        sv4 sv4Var = new sv4(this);
        this.a = sv4Var;
        sv4Var.h(attributeSet, i);
        kq kqVar = new kq(this);
        this.b = kqVar;
        kqVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.b();
        }
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        h44 h44Var;
        kq kqVar = this.b;
        if (kqVar == null || (h44Var = (h44) kqVar.d) == null) {
            return null;
        }
        return (ColorStateList) h44Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        h44 h44Var;
        kq kqVar = this.b;
        if (kqVar == null || (h44Var = (h44) kqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) h44Var.d;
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
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.d();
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
            kqVar.d();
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
                Drawable a = lud.a(imageView.getContext(), i);
                if (a != null) {
                    js3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            kqVar.d();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kq kqVar = this.b;
        if (kqVar != null) {
            h44 h44Var = (h44) kqVar.d;
            h44 h44Var2 = h44Var;
            if (h44Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                h44Var2 = obj;
            }
            h44Var2.c = colorStateList;
            h44Var2.b = true;
            kqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kq kqVar = this.b;
        if (kqVar != null) {
            h44 h44Var = (h44) kqVar.d;
            h44 h44Var2 = h44Var;
            if (h44Var == null) {
                Object obj = new Object();
                kqVar.d = obj;
                h44Var2 = obj;
            }
            h44Var2.d = mode;
            h44Var2.a = true;
            kqVar.d();
        }
    }
}
