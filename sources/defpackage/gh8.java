package defpackage;
public final class gh8 implements tw7 {
    public final int a;
    public final cqc b;
    public final tw7[] c;

    public gh8(int i, cqc cqcVar, tw7[] tw7VarArr) {
        this.a = i;
        this.b = cqcVar;
        this.c = tw7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.x5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cqc cqcVar = this.b;
                if (cqcVar != null) {
                    cqcVar.a(iArr);
                }
                xw7.e().n(this.c[0], i3);
            }
        }
    }
}
