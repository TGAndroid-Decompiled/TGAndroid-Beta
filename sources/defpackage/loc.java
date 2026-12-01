package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class loc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public loc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        yve.d(1, allocate);
        yve.d(0, allocate);
        yve.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        yve.d(this.f, allocate);
        yve.d(this.h, allocate);
        yve.b(allocate, 72.0d);
        yve.b(allocate, 72.0d);
        allocate.putInt(0);
        yve.d(1, allocate);
        allocate.put((byte) (e8f.b(this.n) & 255));
        allocate.put(e8f.a(this.n));
        int b = e8f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        yve.d(24, allocate);
        yve.d(65535, allocate);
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
