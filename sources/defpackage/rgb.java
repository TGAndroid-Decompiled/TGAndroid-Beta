package defpackage;
public final class rgb extends j51 {
    public int y;

    @Override
    public final void setColor(int i) {
        super.setColor(i);
        this.y = i;
        invalidate();
    }
}
