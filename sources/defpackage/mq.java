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
public class mq extends ImageView {
    public final u25 a;
    public final lq b;
    public boolean c;

    public mq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        sbc.a(context);
        this.c = false;
        s9c.a(getContext(), this);
        u25 u25Var = new u25(this);
        this.a = u25Var;
        u25Var.h(attributeSet, i);
        lq lqVar = new lq(this);
        this.b = lqVar;
        lqVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.b();
        }
        lq lqVar = this.b;
        if (lqVar != null) {
            lqVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        w84 w84Var;
        lq lqVar = this.b;
        if (lqVar == null || (w84Var = (w84) lqVar.d) == null) {
            return null;
        }
        return (ColorStateList) w84Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        w84 w84Var;
        lq lqVar = this.b;
        if (lqVar == null || (w84Var = (w84) lqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) w84Var.e;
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
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        lq lqVar = this.b;
        if (lqVar != null) {
            lqVar.b();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        lq lqVar = this.b;
        if (lqVar != null && drawable != null && !this.c) {
            lqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (lqVar != null) {
            lqVar.b();
            if (!this.c) {
                ImageView imageView = (ImageView) lqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(lqVar.b);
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
        lq lqVar = this.b;
        if (lqVar != null) {
            ImageView imageView = (ImageView) lqVar.c;
            if (i != 0) {
                Drawable a = tce.a(imageView.getContext(), i);
                if (a != null) {
                    sw3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            lqVar.b();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        lq lqVar = this.b;
        if (lqVar != null) {
            lqVar.b();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        lq lqVar = this.b;
        if (lqVar != null) {
            w84 w84Var = (w84) lqVar.d;
            if (w84Var == null) {
                w84Var = new w84();
                lqVar.d = w84Var;
            }
            w84Var.d = colorStateList;
            w84Var.c = true;
            lqVar.b();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        lq lqVar = this.b;
        if (lqVar != null) {
            w84 w84Var = (w84) lqVar.d;
            if (w84Var == null) {
                w84Var = new w84();
                lqVar.d = w84Var;
            }
            w84Var.e = mode;
            w84Var.b = true;
            lqVar.b();
        }
    }
}
