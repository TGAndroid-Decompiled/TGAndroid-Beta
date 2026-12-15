package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class utc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public utc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        l1f.d(1, allocate);
        l1f.d(0, allocate);
        l1f.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        l1f.d(this.f, allocate);
        l1f.d(this.h, allocate);
        l1f.b(allocate, 72.0d);
        l1f.b(allocate, 72.0d);
        allocate.putInt(0);
        l1f.d(1, allocate);
        allocate.put((byte) (xdf.b(this.n) & 255));
        allocate.put(xdf.a(this.n));
        int b = xdf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        l1f.d(24, allocate);
        l1f.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override
    public final long getSize() {
        int i;
        long b = b();
        long j = 78 + b;
        if (b + 86 >= 4294967296L) {
            i = 16;
        } else {
            i = 8;
        }
        return j + i;
    }
}
