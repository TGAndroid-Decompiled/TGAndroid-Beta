package defpackage;
public enum b51 {
    SAVED_TO_DOWNLOADS(2131624068, 2, "Box", "Arrow"),
    SAVED_TO_GALLERY(2131624071, 0, "Box", "Arrow", "Mask", "Arrow 2", "Splash"),
    SAVED_TO_MUSIC(2131624073, 2, "Box", "Arrow"),
    SAVED_TO_GIFS(2131624072, 0, "gif");
    
    public final int a;
    public final String[] b;
    public final byte c;

    b51(int i, int i2, String... strArr) {
        this.a = i;
        this.c = i2;
        this.b = strArr;
    }
}
